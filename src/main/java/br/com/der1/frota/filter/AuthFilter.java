package br.com.der1.frota.filter;

import java.io.IOException;
import java.util.Set;

import br.com.der1.frota.model.Colaborador;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter("/*")
public class AuthFilter implements Filter {

    private static final Set<String> ROTAS_ADMIN = Set.of(
        "/cadastrar-veiculo",
        "/atualizar-veiculo",
        "/excluir-veiculo"
    );

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        String contextPath = req.getContextPath();
        String requestUri = req.getRequestURI();
        String path = (contextPath != null && !contextPath.isEmpty() && requestUri.startsWith(contextPath))
                ? requestUri.substring(contextPath.length())
                : requestUri;


        // 1. Rotas públicas e estáticos
        if (path.equals("/login") || path.equals("/login.jsp") || path.equals("/logout")
                || path.startsWith("/css/") || path.startsWith("/js/")
                || path.startsWith("/assets/") || path.startsWith("/img/")) {
            chain.doFilter(request, response);
            return;
        }

        // 2. Sessão autenticada
        HttpSession sessao = req.getSession(false);
        Colaborador usuario = (sessao != null)
                ? (Colaborador) sessao.getAttribute("usuarioLogado")
                : null;

        if (usuario == null) {
            resp.sendRedirect(contextPath + "/login.jsp");
            return;
        }

        // 3. Rotas restritas a ADMIN
        // 3. Rotas restritas a ADMIN
        if (ROTAS_ADMIN.contains(path)) {
            String perfil = usuario.getPerfil();
            boolean isAdmin = perfil != null && "ADMIN".equalsIgnoreCase(perfil.trim());

            if (!isAdmin) {
                resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Acesso restrito a administradores.");
                return;
            }
        }


        // 4. Demais rotas autenticadas (posse/regra de negócio ficam no Servlet/DAO)
        chain.doFilter(request, response);
    }
}
