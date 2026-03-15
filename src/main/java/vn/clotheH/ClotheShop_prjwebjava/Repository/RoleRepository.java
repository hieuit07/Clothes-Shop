package vn.clotheH.ClotheShop_prjwebjava.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import vn.clotheH.ClotheShop_prjwebjava.Model.Role;


public interface RoleRepository extends JpaRepository<Role, Integer>{
	public Boolean existsByName(String name);
	
	Optional<Role> findById(Integer id);
}