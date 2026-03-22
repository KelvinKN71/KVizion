package dao;

import model.Orcamento;
import model.ItemOrcamento;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OrcamentoDAO {

    public void inserir(Orcamento orcamento) {
        String sqlOrcamento = "INSERT INTO orcamento (cliente_id, total) VALUES (?, ?)";
        String sqlItem = "INSERT INTO item_orcamento (orcamento_id, produto_id, quantidade, subtotal) VALUES (?, ?, ?, ?)";

        Connection conn = null;
        PreparedStatement stmtOrcamento = null;
        PreparedStatement stmtItem = null;
        ResultSet rs = null;

        try {
            conn = Conexao.conectar();
            conn.setAutoCommit(false);

            stmtOrcamento = conn.prepareStatement(sqlOrcamento, PreparedStatement.RETURN_GENERATED_KEYS);
            stmtOrcamento.setInt(1, orcamento.getCliente().getId());
            stmtOrcamento.setDouble(2, orcamento.getTotal());
            stmtOrcamento.executeUpdate();

            rs = stmtOrcamento.getGeneratedKeys();

            int idOrcamentoGerado = 0;
            if (rs.next()) {
                idOrcamentoGerado = rs.getInt(1);
            }

            stmtItem = conn.prepareStatement(sqlItem);

            for (ItemOrcamento item : orcamento.getItens()) {
                stmtItem.setInt(1, idOrcamentoGerado);
                stmtItem.setInt(2, item.getProduto().getId());
                stmtItem.setInt(3, item.getQuantidade());
                stmtItem.setDouble(4, item.getSubtotal());
                stmtItem.executeUpdate();
            }

            conn.commit();

        } catch (SQLException e) {
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException e) { e.printStackTrace(); }
            try { if (stmtItem != null) stmtItem.close(); } catch (SQLException e) { e.printStackTrace(); }
            try { if (stmtOrcamento != null) stmtOrcamento.close(); } catch (SQLException e) { e.printStackTrace(); }
            try { if (conn != null) conn.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
    }
}