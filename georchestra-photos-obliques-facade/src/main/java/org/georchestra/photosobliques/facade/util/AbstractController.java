/**
 * SHOM - Search
 */
package org.georchestra.photosobliques.facade.util;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author FNI18300
 *
 */
@AllArgsConstructor(access = AccessLevel.PROTECTED)
public abstract class AbstractController {

	@Getter(value = AccessLevel.PROTECTED)
	private final UtilPageable utilPageable;

}
