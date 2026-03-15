package vn.clotheH.ClotheShop_prjwebjava.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import vn.clotheH.ClotheShop_prjwebjava.Model.Comment;
import vn.clotheH.ClotheShop_prjwebjava.Repository.CommentRepository;

@Service
public class CommentService {
	
	private final CommentRepository cmrp;

    public CommentService(CommentRepository cmrp) {
		super();
		this.cmrp = cmrp;
	}
    public List<Comment> FindAll(){
    	return cmrp.findAll();
    }

	public List<Comment> getAllCommentByProductId(Integer productId){
        return cmrp.findByProductIdOrderByCreatedAtDesc(productId);
    }
	public Comment save(Comment c){
        return cmrp.save(c);
    }
	public Comment findById(Integer id) {
		return cmrp.findById(id).orElse(null);
	}
}
