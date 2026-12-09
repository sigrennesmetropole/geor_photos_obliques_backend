package org.georchestra.photosobliques.facade.controller.phototheque;

import java.util.List;

import org.georchestra.photosobliques.facade.controller.api.OwnersApi;
import org.georchestra.photosobliques.facade.util.AbstractController;
import org.georchestra.photosobliques.facade.util.UtilPageable;
import org.georchestra.photosobliques.service.sm.photo.PhotoObliqueService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author NCA20245
 */
@RestController
public class OwnersApiController extends AbstractController implements OwnersApi {

	private final PhotoObliqueService photoObliqueService;

	public OwnersApiController(PhotoObliqueService photoObliqueService, UtilPageable utilPageable) {
		super(utilPageable);
		this.photoObliqueService = photoObliqueService;
	}

	@Override
	public ResponseEntity<List<String>> availableOwners(String geometry) throws Exception {
		return ResponseEntity.ok(photoObliqueService.searchOwners(geometry));
	}

}
