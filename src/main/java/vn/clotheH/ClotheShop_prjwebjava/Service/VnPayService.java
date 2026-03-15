package vn.clotheH.ClotheShop_prjwebjava.Service;

import java.math.BigDecimal;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpServletRequest;
import vn.clotheH.ClotheShop_prjwebjava.Dto.VnPayUtil;

@Service
public class VnPayService {

    @Value("${vnpay.tmnCode}")
    private String tmnCode;

    @Value("${vnpay.hashSecret}")
    private String hashSecret;

    @Value("${vnpay.payUrl}")
    private String payUrl;

    @Value("${vnpay.returnUrl}")
    private String returnUrl;

    public String createPaymentUrl(BigDecimal amount, String orderId) throws Exception {

        Map<String, String> vnp = new HashMap<>();

        vnp.put("vnp_Version", "2.1.0");
        vnp.put("vnp_Command", "pay");
        vnp.put("vnp_TmnCode", tmnCode);
        vnp.put("vnp_Amount", amount.multiply(BigDecimal.valueOf(100)).toBigInteger().toString());
        vnp.put("vnp_CurrCode", "VND");
        vnp.put("vnp_TxnRef", orderId);
        vnp.put("vnp_OrderInfo", "Thanh toan don hang " + orderId);
        vnp.put("vnp_OrderType", "other");
        vnp.put("vnp_Locale", "vn");
        vnp.put("vnp_ReturnUrl", returnUrl);
        vnp.put("vnp_IpAddr", "127.0.0.1");
        vnp.put("vnp_CreateDate",
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")));

        String secureHash = hashAllFields(vnp, hashSecret);
        String query = buildQuery(vnp);
        System.out.println("SECURE HASH = " + secureHash);
        return payUrl + "?" + query + "&vnp_SecureHash=" + secureHash;
    }
//    public boolean verify(HttpServletRequest request) {
//        try {
//            Map<String, String> fields = new HashMap<>();
//
//            Enumeration<String> params = request.getParameterNames();
//            while (params.hasMoreElements()) {
//                String name = params.nextElement();
//                if (name.startsWith("vnp_") && !name.equals("vnp_SecureHash")) {
//                    fields.put(name, request.getParameter(name));
//                }
//            }
//
//            // Sort theo key
//            List<String> keys = new ArrayList<>(fields.keySet());
//            Collections.sort(keys);
//
//            StringBuilder hashData = new StringBuilder();
//            for (String key : keys) {
//                hashData.append(key)
//                        .append("=")
//                        .append(fields.get(key))
//                        .append("&");
//            }
//
//            // Xóa dấu & cuối
//            hashData.deleteCharAt(hashData.length() - 1);
//
//            String myHash = VnPayUtil.hmacSHA512(hashSecret, hashData.toString());
//            String vnpHash = request.getParameter("vnp_SecureHash");
//
//            return myHash.equalsIgnoreCase(vnpHash);
//
//        } catch (Exception e) {
//            return false;
//        }
//    }
    public static String buildHashData(Map<String, String> params) {
        return params.entrySet().stream()
            .filter(e -> e.getValue() != null && !e.getValue().isEmpty())
            .sorted(Map.Entry.comparingByKey())   // 🔥 BẮT BUỘC SORT
            .map(e -> e.getKey() + "=" + e.getValue())
            .collect(Collectors.joining("&"));
    }


    public static String hmacSHA512(String key, String data) throws Exception {
        Mac mac = Mac.getInstance("HmacSHA512");
        SecretKeySpec secretKey = new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "HmacSHA512");
        mac.init(secretKey);
        byte[] rawHmac = mac.doFinal(data.getBytes(StandardCharsets.UTF_8));
        return HexFormat.of().formatHex(rawHmac);
    }
    public static String hashAllFields(Map<String, String> fields, String secretKey) throws Exception {
        List<String> fieldNames = new ArrayList<>(fields.keySet());
        Collections.sort(fieldNames);

        StringBuilder sb = new StringBuilder();
        for (String fieldName : fieldNames) {
            String value = fields.get(fieldName);
            if (value != null && !value.isEmpty()) {
                sb.append(fieldName)
                  .append("=")
                  .append(URLEncoder.encode(value, StandardCharsets.UTF_8))
                  .append("&");
            }
        }
        sb.deleteCharAt(sb.length() - 1);
        System.out.println("HASH DATA = " + sb.toString());

        return hmacSHA512(secretKey, sb.toString());
    }
    public static String buildQuery(Map<String, String> fields) throws Exception {
        List<String> fieldNames = new ArrayList<>(fields.keySet());
        Collections.sort(fieldNames);

        StringBuilder query = new StringBuilder();
        for (String fieldName : fieldNames) {
            String value = fields.get(fieldName);
            if (value != null && !value.isEmpty()) {
                query.append(fieldName)
                     .append("=")
                     .append(URLEncoder.encode(value, StandardCharsets.UTF_8))
                     .append("&");
            }
        }
        query.deleteCharAt(query.length() - 1);
        return query.toString();
    }
}

