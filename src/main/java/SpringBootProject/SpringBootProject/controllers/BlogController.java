package SpringBootProject.SpringBootProject.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import SpringBootProject.models.Posts;
import SpringBootProject.repo.PostRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller 
public class BlogController {
    private final PostRepository postRepository;

    public BlogController(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    @GetMapping("/blog")
    public String blogMain(Model model){
        model.addAttribute("posts", postRepository.findAll());
        return "blog-main";
    }

    @GetMapping("/blog/add")
    public String blogAdd(Model model){
        return "blog-add";
    }


    @GetMapping("/blog/{id}")
    public String blogPost(@PathVariable String id, Model model) {
        var post = postRepository.findById(id);
        if (post.isEmpty()) {
            return "redirect:/blog";
        }
        post.get().setViewsCount(post.get().getViewsCount() + 1);
        postRepository.save(post.get());

        model.addAttribute("post", post.get());
        return "blog-post";
    }

    @PostMapping("/blog/add")
    public String blogAddPost(@RequestParam String title, @RequestParam String text, @RequestParam String[] tags, @RequestParam String imageUrl) {
        Posts post = new Posts(title, text, tags, 0, imageUrl);
        postRepository.save(post);
        return "redirect:/blog";
    }
    @GetMapping("/blog/{id}/edit")
    public String blogEditPost(@PathVariable String id, Model model) {
        var post = postRepository.findById(id);
        if (post.isEmpty()) {
            return "redirect:/blog";
        }
        model.addAttribute("post", post.get());
        return "blog-edit";
    }

    @PostMapping("/blog/{id}/edit")
    public String updatePost(@PathVariable String id, @RequestParam String title, @RequestParam String text, @RequestParam String[] tags, @RequestParam String imageUrl ) {
        Posts post = postRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid post ID: " + id));
        post.setTitle(title);
        post.setText(text);
        post.setTags(tags);
        post.setImageUrl(imageUrl);
        postRepository.save(post);
        return "redirect:/blog";
    }
    @PostMapping("/blog/{id}/delete")
    public String deletePost(@PathVariable String id) {
        postRepository.deleteById(id);
        return "redirect:/blog";
    }
    
    
}
