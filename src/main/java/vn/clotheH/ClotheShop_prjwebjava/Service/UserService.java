package vn.clotheH.ClotheShop_prjwebjava.Service;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import vn.clotheH.ClotheShop_prjwebjava.Dto.ClotheConstant;
import vn.clotheH.ClotheShop_prjwebjava.Dto.UserDto;
import vn.clotheH.ClotheShop_prjwebjava.Model.Product;
import vn.clotheH.ClotheShop_prjwebjava.Model.Role;
import vn.clotheH.ClotheShop_prjwebjava.Model.User;
import vn.clotheH.ClotheShop_prjwebjava.Repository.RoleRepository;
import vn.clotheH.ClotheShop_prjwebjava.Repository.UserRepository;



@Service
public class UserService implements ClotheConstant{
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    private final UserRepository urp;
    private final RoleRepository rrp;
    public UserService(UserRepository urp,RoleRepository rrp) {
    	this.urp = urp;
    	this.rrp = rrp;
      }
    
    public List<User> FindAll(){
    	return urp.findAll();
    }
    public User findByEmail(String email){
    	return urp.findByEmail(email).orElse(null);
    }
    public User findByUsername(String username){
    	return urp.findByUsername(username).orElse(null);
    }
    public User SaveUser(User user) {
    	return urp.save(user);
    }
    
    public Boolean existsByName(String username) {
  	  return urp.existsByUsername(username);
    }
    public User findById(Integer id) {
  	  return urp.findById(id).get();
  }
    public Boolean isExistFile(MultipartFile file) {
 	   if(file != null && file.getOriginalFilename() != null && file.getOriginalFilename().length() >0) {
 		   return Boolean.TRUE;
 	   }
 	   return Boolean.FALSE;
    }

    public User insert(UserDto userDto,List<Integer> roleids,MultipartFile avatarFile) {
  		
  		User user = new User();
  		user.setId(null);
          
  		user.setUsername(userDto.getUsername());;
  		user.setAddress(userDto.getAddress());
  		user.setFirstname(userDto.getFirstname());
  		user.setLastname(userDto.getLastname());
  		user.setEmail(userDto.getEmail());
  		user.setMobile(userDto.getMobile());
  		user.setDescription(userDto.getDescription());
  		user.setPassword(passwordEncoder.encode(userDto.getPassword()));
  		user.setStatus(userDto.getStatus() != null ? userDto.getStatus() : Boolean.TRUE);
  		for (Integer id : roleids) {
               Role role = rrp.getReferenceById(id);
               user.addRelationalUserRole(role);
               rrp.save(role);
          }
  		if(isExistFile(avatarFile)) {
 		   user.setAvatar("User/Avatar/"+ avatarFile.getOriginalFilename());
 		   String path= FOLDER_UPLOAD + "User/Avatar/"+ avatarFile.getOriginalFilename();
 		   File file= new File(path);
 		   try {
 			   avatarFile.transferTo(file);
 		   } catch (IOException e) {
 			   System.out.println(e.getMessage());
 		}
 	   }else {
 		   user.setAvatar(null);
 	   }
  		// Ngày: nếu muốn tự set tại DB/Entity thì dùng @PrePersist/@PreUpdate; tạm thời
  		// xử lý đơn giản
  		user.setCreateDate(userDto.getCreateDate());
  		user.setUpdateDate(userDto.getUpdateDate());

        if(userDto.getCreateById() != null && userDto.getCreateById() != 0) {
        	User creator =urp.getReferenceById(userDto.getCreateById());
        	user.setCreateBy(creator);
        }else {
        	user.setCreateBy(null);
        }
  		
  		return urp.save(user);
  	}
    
    public User update(Integer id,UserDto userDto,MultipartFile avatarFile,List<Integer> roleids) throws IOException {
  	   User user = findById(id);
  	   
  	   user.setAddress(userDto.getAddress());
  	   user.setFirstname(userDto.getFirstname());
  	   user.setLastname(userDto.getLastname());
  	   user.setEmail(userDto.getEmail());
  	   user.setMobile(userDto.getMobile());
  	   user.setDescription(userDto.getDescription());
  	   user.setUpdateDate(userDto.getUpdateDate());
  	   if(userDto.getPassword() != null) {
  	       user.setPassword(passwordEncoder.encode(userDto.getPassword()));
  	   }
  	 for (Integer ids : roleids) {
         Role role = rrp.getReferenceById(ids);
         user.addRelationalUserRole(role);
    }
  	   if(isExistFile(avatarFile)) {
		   if(user.getAvatar() != null) {
			   String path= FOLDER_UPLOAD + "User/Avatar/" + user.getAvatar();
			   File file= new File(path);
			   file.delete();
		   }
		   user.setAvatar("User/Avatar/" + avatarFile.getOriginalFilename());
		   String path= FOLDER_UPLOAD + "User/Avatar/" + avatarFile.getOriginalFilename();
		   File file= new File(path);
		   avatarFile.transferTo(file);
	   }
  	   
  	   if(userDto.getCreateById() != null && userDto.getCreateById() != 0) {
  		   user.setCreateBy(urp.getReferenceById(userDto.getCreateById()));
  	   }
  	   if(userDto.getUpdateById() != null && userDto.getUpdateById() != 0) {
  		  user.setUpdateBy(urp.getReferenceById(userDto.getUpdateById()));
  	   }
  	   
  	   return urp.save(user); 
    }
    public void DeleteUser(Integer id) {
    	User user=findById(id);
 	   if(user == null) {
 		   return;
 	   }
 	   user.setStatus(false);
 	   urp.save(user);
    }
}
