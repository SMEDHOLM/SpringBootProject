/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package SpringBootProject.SpringBootProject.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import SpringBootProject.repo.PostRepository;

@Controller
public class MainController {
	private final PostRepository postRepository;

	public MainController(PostRepository postRepository) {
		this.postRepository = postRepository;
	}

	@GetMapping("/")
	public String home(Model model) {
		model.addAttribute("carouselPosts", postRepository.findTop3ByOrderByIdDesc());
		return "home";
	}

}