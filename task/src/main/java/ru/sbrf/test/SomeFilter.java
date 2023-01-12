package ru.sbrf.test;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebFilter("/**")
@Component
@Order(4)
public class SomeFilter implements Filter
{
	@Override
	public void doFilter(ServletRequest request, ServletResponse response,
	                     FilterChain chain) throws IOException, ServletException
	{
		var rq = (HttpServletRequest) request;
		var res = (HttpServletResponse) response;
		var requestUrl = rq.getRequestURL().toString().replace(rq.getRequestURI(), "");
		if (rq.getRequestURI().contains("calc")) {
			try {
				Thread.sleep(1500);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		chain.doFilter(request, response);
	}

	@Override
	public void init(FilterConfig filterConfig) {
		// ...
	}

	@Override
	public void destroy() {
		// ...
	}
}
