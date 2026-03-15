package vn.clotheH.ClotheShop_prjwebjava.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import vn.clotheH.ClotheShop_prjwebjava.Model.FlashSale;
import vn.clotheH.ClotheShop_prjwebjava.Model.Product;
import vn.clotheH.ClotheShop_prjwebjava.Repository.FlashSaleRepository;

@Service
public class FlashSaleService {
	
    
    private final FlashSaleRepository repoFlashsale;
    
    public FlashSaleService(FlashSaleRepository repoFlashsale) {
		this.repoFlashsale = repoFlashsale;
	}

	// Số lần retry khi bị conflict
    private static final int MAX_RETRY = 3;

    @Transactional
    public boolean buy(Integer flashSaleId){

        for(int i = 0; i < MAX_RETRY; i++){

            try{
                FlashSale sale = repoFlashsale.findById(flashSaleId)
                        .orElseThrow();

                // Check thời gian
                LocalDateTime now = LocalDateTime.now();

                if(!sale.getStatus() || now.isBefore(sale.getStartTime()) || now.isAfter(sale.getEndTime())) {
                    return false;
                }
               

                // Check số lượng
                if(sale.getSold() >= sale.getQuantity()) {
                	 return false;
                }
                // Mua
                sale.setSold(sale.getSold() + 1);

                // Save → check version
                repoFlashsale.saveAndFlush(sale);

                return true; // Thành công ✅

            }catch(ObjectOptimisticLockingFailureException e){
                // Có người mua trước → retry
            }
        }

        return false; // Fail sau nhiều lần thử
    }

    public List<FlashSale> getActiveSales(){
        return repoFlashsale.findActive(LocalDateTime.now());
    }
    // Lưu
    public FlashSale save(FlashSale sale) {
        return repoFlashsale.save(sale);
    }

    // Tìm theo id
    public FlashSale findById(Integer id) {
        return repoFlashsale.findById(id).orElse(null);
    }
    public List<FlashSale> getAll() {
    	return repoFlashsale.findAll();
    }
    public void DeleteFlashsale(Integer id) {
    	FlashSale fs=findById(id);
 	   if(fs == null) {
 		   return;
 	   }
 	   fs.setStatus(false);
 	   repoFlashsale.save(fs);
    }
}
