package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Produto;
import service.ProdutoService;

import java.io.IOException;
import java.util.List;

@WebServlet("/produto")
public class ProdutoServlet extends HttpServlet {

    private ProdutoService service = new ProdutoService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("usuario") == null) {
            resp.sendRedirect("index.jsp");
            return;
        }
        String acao = req.getParameter("acao");
        if ("editar".equals(acao)) {
            int id = Integer.parseInt(req.getParameter("id"));
            Produto p = service.buscarPorId(id);
            req.setAttribute("produto", p);
        }

        if ("excluir".equals(acao)) {
            int id = Integer.parseInt(req.getParameter("id"));
            service.excluir(id);
            resp.sendRedirect("produto?msg=excluido");
            return;
        }

        List<Produto> lista = service.listar();
        req.setAttribute("produtos", lista);

        RequestDispatcher rd = req.getRequestDispatcher("WEB-INF/pages/produtos.jsp");

        rd.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("usuario") == null) {
            resp.sendRedirect("index.jsp");
            return;
        }
        String idParam = req.getParameter("id");
        String nome = req.getParameter("nome");
        String descricao = req.getParameter("descricao");
        double preco = Double.parseDouble(req.getParameter("preco"));
        int quantidade = Integer.parseInt(req.getParameter("quantidade"));

        Produto p = new Produto(nome, descricao, preco, quantidade);

        if (idParam != null && !idParam.isEmpty()) {
            p.setId(Integer.parseInt(idParam));
            service.atualizar(p);
            resp.sendRedirect("produto?msg=editado");
        } else {
            service.inserir(p);
            resp.sendRedirect("produto?msg=salvo");
        }
    }
}