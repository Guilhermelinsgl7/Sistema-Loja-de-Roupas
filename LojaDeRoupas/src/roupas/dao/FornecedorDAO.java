/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package roupas.dao;

import java.sql.Connection;
import roupas.jdbc.ConnectionFactory;
import roupas.objects.Fornecedor;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
/**
 *
 * @author Adriana
 */
public class FornecedorDAO {
    
private Connection conFor;
    
    public FornecedorDAO(){
        this.conFor = new ConnectionFactory().getConnection();
    }
    
    public void adicionarFornecedor(Fornecedor obj){
        try {
            String sql = "insert into fornecedor (nome, cnpj, contato, email, endereco, cidade, bairro, cep, uf) "
                    + "value (?,?,?,?,?,?,?,?,?)";
            PreparedStatement stm = conFor.prepareStatement(sql);
            stm.setString(1, obj.getNome());
            stm.setString(2, obj.getCnpj());
            stm.setString(3, obj.getContato());
            stm.setString(4, obj.getEmail());
            stm.setString(5, obj.getEndereco());
            stm.setString(6, obj.getCidade());
            stm.setString(7, obj.getBairro());
            stm.setString(8, obj.getCep());
            stm.setString(9, obj.getUf());
            
            stm.execute();
            stm.close();
            
            JOptionPane.showMessageDialog(null, "Cadastrado realizado com sucesso");
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error ao cadastrar:" + " " +e);
        }
    }
    
    public void updateFornecedor(Fornecedor obj){
        try {
            String sql = "update fornecedor set nome=?, cnpj=?, contato=?, email=?, endereco=?,"
                    + " cidade=?, bairro=?, cep=?, uf=? where id=?";
            
            PreparedStatement stm = conFor.prepareStatement(sql);
            stm.setString(1, obj.getNome());
            stm.setString(2, obj.getCnpj());
            stm.setString(3, obj.getContato());
            stm.setString(4, obj.getEmail());
            stm.setString(5, obj.getEndereco());
            stm.setString(6, obj.getCidade());
            stm.setString(7, obj.getBairro());
            stm.setString(8, obj.getCep());
            stm.setString(9, obj.getUf());
            stm.setInt(10, obj.getId());
            
            stm.execute();
            stm.close();
            
            JOptionPane.showMessageDialog(null, "Cadastrado alterado com sucesso");
                    
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao atualizar cadastro:"+" "+e);
        }
    }
    
    public void deleteFornecedor(Fornecedor obj){
        try {
            String sql ="delete from fornecedor where id=?";
            
            PreparedStatement stm = conFor.prepareStatement(sql);
            stm.setInt(1,obj.getId());
            
            stm.execute();
            stm.close();
            
            JOptionPane.showMessageDialog(null, "Cadastrado excluido com sucesso");
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao excluir cadastro:"+" "+e);
        }
    }
    
    public List<Fornecedor> listarNomeFornecedorParaProd(){
        try {
            List<Fornecedor> listaForProd = new ArrayList<>();
            
            String sql = "select nome from fornecedor";
            
            PreparedStatement stm = conFor.prepareStatement(sql);
            ResultSet rs = stm.executeQuery();
            
            while(rs.next()){
                Fornecedor obj = new Fornecedor();
                
                obj.setNome(rs.getString("nome"));
                listaForProd.add(obj);
            }
            return listaForProd;
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao Listar nome:"+" "+e);
                return null;
        }
    }
    
    public List<Fornecedor> listarFornecedorParaProd(){
        try {
            List<Fornecedor> listaForProd = new ArrayList<>();
            
            String sql = "select id,nome from fornecedor";
            
            PreparedStatement stm = conFor.prepareStatement(sql);
            ResultSet rs = stm.executeQuery();
            
            while(rs.next()){
                Fornecedor obj = new Fornecedor();
                
                obj.setId(rs.getInt("id"));
                obj.setNome(rs.getString("nome"));
                listaForProd.add(obj);
            }
            return listaForProd;
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao Listar:"+" "+e);
                return null;
        }
    }
    public List<Fornecedor> listarFornecedor(){
            try {
                List<Fornecedor> lista = new ArrayList<>();
                
                String sql = "select * from fornecedor";
                
                PreparedStatement stm = conFor.prepareStatement(sql);
                ResultSet rs = stm.executeQuery();
                
                while (rs.next()){
                    Fornecedor obj = new Fornecedor();
                    
                    obj.setId(rs.getInt("id"));
                    obj.setNome(rs.getString("nome"));
                    obj.setCnpj(rs.getString("cnpj"));
                    obj.setContato(rs.getString("contato"));
                    obj.setEmail(rs.getString("email"));
                    obj.setEndereco(rs.getString("endereco"));
                    obj.setCidade(rs.getString("cidade"));
                    obj.setBairro(rs.getString("bairro"));
                    obj.setCep(rs.getString("cep"));
                    obj.setUf(rs.getString("uf"));
                    
                    lista.add(obj);
                }
                return lista;
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Erro ao Listar:"+" "+e);
                return null;
            }
}
        public List<Fornecedor> buscarFornecedorPorNome(String nome){
        try {
            List<Fornecedor> lista = new ArrayList();
            
            String sql ="select * from fornecedor where nome like ?";
            PreparedStatement stmt = conFor.prepareStatement(sql);
            stmt.setString(1,nome);
            ResultSet rs = stmt.executeQuery();
            
            while(rs.next()){
                Fornecedor obj = new Fornecedor();
                
                    obj.setId(rs.getInt("id"));
                    obj.setNome(rs.getString("nome"));
                    obj.setCnpj(rs.getString("cnpj"));
                    obj.setContato(rs.getString("contato"));
                    obj.setEmail(rs.getString("email"));
                    obj.setEndereco(rs.getString("endereco"));
                    obj.setCidade(rs.getString("cidade"));
                    obj.setBairro(rs.getString("bairro"));
                    obj.setCep(rs.getString("cep"));
                    obj.setUf(rs.getString("uf"));
                    
		     lista.add(obj);           
            }
            return lista;
        } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Erro ao Buscar Fornecedor:"+" "+e);
                return null;
        }
    }
}