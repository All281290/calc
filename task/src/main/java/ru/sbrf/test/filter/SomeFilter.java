package ru.sbrf.test.filter;

import org.springframework.stereotype.Component;
import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;


@Component
@WebFilter("/*")

public class SomeFilter implements Filter {
	private static final String CALC_PATH = "/calc";

	@Override
	public void doFilter(ServletRequest request, ServletResponse response,
						 FilterChain chain) throws IOException, ServletException {

		HttpServletRequest rq = (HttpServletRequest) request;

		if (rq.getRequestURI().contains(CALC_PATH)) {
			try {
				Thread.sleep(1500);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}

		chain.doFilter(request, response);
	}
}
