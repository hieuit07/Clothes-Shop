package vn.clotheH.ClotheShop_prjwebjava.Dto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


public class cartNoLogin {
	private List<CartItemNoLogin> items= new ArrayList<CartItemNoLogin>();

	   public List<CartItemNoLogin> getItems() {
		return items;
	   }

	   public void setItems(List<CartItemNoLogin> items) {
		this.items = items;
	   }
	   
	   public int findById(Integer productId) {
		   for(int i=0; i< this.items.size(); i++) {
			   if(this.items.get(i).getProductId() == productId) {
				   return i;
			   }
		   }
		   return -1;
	   }
	   public BigDecimal getTotalCartPrice() {
		   BigDecimal total = BigDecimal.ZERO;
		   for(CartItemNoLogin item : this.items) {
			   total= total.add(item.getTotalPrice());
		   }
		   return total;
	   }
	   public int getTotalProducts() {
		   int total=0;
		   for(CartItemNoLogin item : this.items) {
			   total+= item.getQuantity();
		   }
		   return total;
	   }
}
