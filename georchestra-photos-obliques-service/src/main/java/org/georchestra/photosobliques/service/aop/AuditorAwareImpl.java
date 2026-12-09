/**
 * SHOM - Search
 */
package org.georchestra.photosobliques.service.aop;

import java.util.Optional;

import org.georchestra.photosobliques.service.helper.acl.ACLHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

/**
 *
 * @author FNI18300
 *
 */
@Component
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class AuditorAwareImpl implements AuditorAware<String> {

	private static final String DEFAULT_LOGIN = "anonymous";

	private final ACLHelper utilContextHelper;

	@Override
	public Optional<String> getCurrentAuditor() {
		String login = utilContextHelper.getAuthenticatedUserLogin();
		if (login == null) {
			login = DEFAULT_LOGIN;
		}
		return Optional.of(login);
	}

}
