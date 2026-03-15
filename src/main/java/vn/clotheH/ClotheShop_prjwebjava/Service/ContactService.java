package vn.clotheH.ClotheShop_prjwebjava.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import vn.clotheH.ClotheShop_prjwebjava.Model.Contacts;
import vn.clotheH.ClotheShop_prjwebjava.Repository.ContactsRepository;

@Service
public class ContactService {
   @Autowired
   private ContactsRepository contactRepo;
   public void saveContact(Contacts contacts) {
	   contactRepo.save(contacts);
   }
   public List<Contacts> FindAll(){
	   return contactRepo.findAll();
   }
   public Contacts findById(Integer id) {
	   return contactRepo.findById(id).orElse(null);
   }
}
