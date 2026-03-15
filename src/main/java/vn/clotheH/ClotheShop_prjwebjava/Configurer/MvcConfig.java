package vn.clotheH.ClotheShop_prjwebjava.Configurer;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import vn.clotheH.ClotheShop_prjwebjava.Dto.ClotheConstant;

@Configuration
public class MvcConfig implements WebMvcConfigurer, ClotheConstant{
	public void addResourceHandlers(ResourceHandlerRegistry registry) {
		
		registry.addResourceHandler("/UploadFiles/**").addResourceLocations(
				"file:" + FOLDER_UPLOAD);
	}
}