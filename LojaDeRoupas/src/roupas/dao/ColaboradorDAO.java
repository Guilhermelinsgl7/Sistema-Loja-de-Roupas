/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package roupas.dao;

import java.sql.Connection;
import roupas.jdbc.ConnectionFactory;
import roupas.objects.Colaborador;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
/**
 *
 * @author Adriana
 */
public class ColaboradorDAO {
    
    private Connection con;
    
    public ColaboradorDAO(){
        this.con = new ConnectionFactory().getConnection();
    }
    
    public void adicionarFuncionario(Colaborador obj){
        try {
            String sql = "insert into funcionario (login, senha, nivelacesso, nome) "
                    + "value (?,?,?,?)";
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, obj.getLogin());
            stm.setString(2, obj.getSenha());
            stm.setString(3, obj.getNivelAcesso());
            stm.setString(4, obj.getNome());

            
            stm.execute();
            stm.close();
            
            JOptionPane.showMessageDialog(null, "Cadastrado realizado com sucesso");
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error ao cadastrar:" + " " +e);
        }
    }
    
    public void updateFuncionario(Colaborador obj){
        try {
            String sql = "update funcionario set login=?, senha=?, nivelacesso=?, nome=?";
            
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, obj.getLogin());
            stm.setString(2, obj.getSenha());
            stm.setString(3, obj.getNivelAcesso());
            stm.setString(4, obj.getNome());

            stm.setInt(5, obj.getId());
            
            stm.execute();
            stm.close();
            
            JOptionPane.showMessageDialog(null, "Cadastrado alterado com sucesso");
                    
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao atualizar cadastro:"+" "+e);
        }
    }
    
    public void deleteFuncionario(Colaborador obj){
        try {
            String sql ="delete from funcionario where id=?";
            
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setInt(1,obj.getId());
            
            stm.execute();
            stm.close();
            
            JOptionPane.showMessageDialog(null, "Cadastrado excluido com sucesso");
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao excluir cadastro:"+" "+e);
        }
    }
    
    public List<Colaborador> listarFuncionario(){
            try {
                List<Colaborador> lista = new ArrayList<>();
                
                String sql = "select * from funcionario";
                
                PreparedStatement stm = con.prepareStatement(sql);
                ResultSet rs = stm.executeQuery();
                
                while (rs.next()){
                    Colaborador obj = new Colaborador();
                    
                    obj.setId(rs.getInt("id"));
                    obj.setLogin(rs.getString("login"));
                    obj.setSenha(rs.getString("senha"));
                    obj.setNivelAcesso(rs.getString("nivelacesso"));
                    obj.setNome(rs.getString("nome"));
                    
                    lista.add(obj);
                }
                return lista;
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Erro ao Listar:"+" "+e);
                return null;
            }
}
    public List<Colaborador> buscarFuncionarioPorNome(String nome){
        try {
            List<Colaborador> lista = new ArrayList();
            
            String sql ="select * from funcionario where nome like ?";
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1,nome);
            ResultSet rs = stmt.executeQuery();
            
            while(rs.next()){
                Colaborador obj = new Colaborador();
                
                    obj.setId(rs.getInt("id"));
                    obj.setLogin(rs.getString("login"));
                    obj.setSenha(rs.getString("senha"));
                    obj.setNivelAcesso(rs.getString("nivelacesso"));
                    obj.setNome(rs.getString("nome"));
                    
                    lista.add(obj);           
            }
            return lista;
        } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Erro ao Buscar Funcionario:"+" "+e);
                return null;
        }
    }
    
}    
    
