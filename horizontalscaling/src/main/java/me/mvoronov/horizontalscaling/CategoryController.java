package me.mvoronov.horizontalscaling;

import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/categories")
@RestController
public class CategoryController {

	@Value("${categories}")
	private List<String> categories;

	@GetMapping
	public List<String> getCategories() {
		return categories;
	}
}
