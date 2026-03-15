package vn.clotheH.ClotheShop_prjwebjava.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import vn.clotheH.ClotheShop_prjwebjava.Model.SaleOrder;
import vn.clotheH.ClotheShop_prjwebjava.Model.SaleOrderProduct;
import vn.clotheH.ClotheShop_prjwebjava.Repository.SaleOrderProductRepository;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;
    
    @Autowired
    private TemplateEngine templateEngine;
    
    @Autowired
    private SaleOrderProductRepository saleOrderProductRepo;

    public void sendHtmlMail(String to, String subject, String html)
            throws MessagingException {

        MimeMessage message = mailSender.createMimeMessage();

        MimeMessageHelper helper =
            new MimeMessageHelper(message, true, "UTF-8");

        helper.setTo(to);
        helper.setSubject(subject);
        helper.setText(html, true);

        mailSender.send(message);
    }
    
    public void sendHtmlOrderMail(SaleOrder order) throws Exception {

        Context context = new Context();

        context.setVariable("name", order.getCustomerName());
        context.setVariable("orderId", order.getCode());
        context.setVariable("address", order.getCustomerAddress());
        context.setVariable("details", saleOrderProductRepo.findBySaleOrder(order));
        context.setVariable("total", order.getTotal());

        String html = templateEngine.process("customer/Order/SendOrderToEmail", context);

        sendHtmlMail(
            order.getCustomerEmail(),
            "Xác nhận đơn hàng :" + order.getCode(),
            html
        );
    }
}
