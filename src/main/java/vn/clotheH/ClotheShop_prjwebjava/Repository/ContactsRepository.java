package vn.clotheH.ClotheShop_prjwebjava.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import vn.clotheH.ClotheShop_prjwebjava.Model.Comment;
import vn.clotheH.ClotheShop_prjwebjava.Model.Contacts;

public interface ContactsRepository extends JpaRepository<Contacts, Integer>,JpaSpecificationExecutor<Contacts> {
	  Optional<Contacts> findById(Integer id);
}
