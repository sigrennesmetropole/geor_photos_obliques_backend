package org.georchestra.photosobliques.facade.controller.phototheque;

import java.util.List;

import org.georchestra.photosobliques.facade.controller.api.YearsApi;
import org.georchestra.photosobliques.facade.util.AbstractController;
import org.georchestra.photosobliques.facade.util.UtilPageable;
import org.georchestra.photosobliques.service.sm.photo.PhotoObliqueService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author NCA20245
 */
@RestController
public class YearsApiController extends AbstractController implements YearsApi {

	private final PhotoObliqueService photoObliqueService;

	public YearsApiController(PhotoObliqueService photoObliqueService, UtilPageable utilPageable) {
		super(utilPageable);
		this.photoObliqueService = photoObliqueService;
	}

	@Override
	public ResponseEntity<List<Integer>> availableYears(String geometry) throws Exception {
		return ResponseEntity.ok(photoObliqueService.searchYears(geometry));
	}
}
