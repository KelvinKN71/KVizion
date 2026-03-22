package dao;

import model.Venda;
import model.ItemVenda;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class VendaDAO {

    public void inserir(Venda venda) {
        String sqlVenda = "INSERT INTO venda (cliente_id, total) VALUES (?, ?)";
        String sqlItem = "INSERT INTO item_venda (venda_id, produto_id, quantidade, subtotal) VALUES (?, ?, ?, ?)";

        Connection conn = null;
        PreparedStatement stmtVenda = null;
        PreparedStatement stmtItem = null;
        ResultSet rs = null;

        try {
            conn = Conexao.conectar();
            conn.setAutoCommit(false);

            stmtVenda = conn.prepareStatement(sqlVenda, PreparedStatement.RETURN_GENERATED_KEYS);
            stmtVenda.setInt(1, venda.getCliente().getId());
            stmtVenda.setDouble(2, venda.getTotal());
            stmtVenda.executeUpdate();

            rs = stmtVenda.getGeneratedKeys();

            int idVendaGerado = 0;
            if (rs.next()) {
                idVendaGerado = rs.getInt(1);
            }

            stmtItem = conn.prepareStatement(sqlItem);

            for (ItemVenda item : venda.getItens()) {
                stmtItem.setInt(1, idVendaGerado);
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
            try { if (stmtVenda != null) stmtVenda.close(); } catch (SQLException e) { e.printStackTrace(); }
            try { if (conn != null) conn.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
    }
}