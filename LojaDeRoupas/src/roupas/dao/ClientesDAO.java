/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package roupas.dao;

import java.sql.Connection;
import roupas.jdbc.ConnectionFactory;
import roupas.objects.Clientes;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
/**
 *
 * @author Adriana
 */
public class ClientesDAO {
    
    private Connection con;
    
    public ClientesDAO(){
        this.con = new ConnectionFactory().getConnection();
    }
    
    public void adicionarCliente(Clientes obj){
        try {
            String sql = "insert into clientes (nome, cpf, contato, email, data, endereco, cidade, uf, cep, bairro"
                    + "values (?,?,?,?,?,?,?,?,?)";
            
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, obj.getNome());
            stm.setString(2, obj.getCpf());
            stm.setString(3, obj.getContato());
            stm.setString(4, obj.getEmail());
            stm.setString(5, obj.getData());
            stm.setString(6, obj.getEndereco());
            stm.setString(7, obj.getCidade());
            stm.setString(8, obj.getUf());
            stm.setString(9, obj.getCep());
            stm.setString(10, obj.getBairro());
            
            stm.execute();
            stm.close();
            
            JOptionPane.showMessageDialog(null, "Cadastro efetuado com sucesso");
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro: " + e);
        }
    }
    
    public void updateCliente(Clientes obj){
        try {
            String sql = "update clientes set nome=?, cpf=?, contato=?, email=?,"
                    + " data=?, endereco=?, cidade=?, uf=?, cep=?, bairro=? where id=?";
            
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, obj.getNome());
            stm.setString(2, obj.getCpf());
            stm.setString(3, obj.getContato());
            stm.setString(4, obj.getEmail());
            stm.setString(5, obj.getData());
            stm.setString(6, obj.getEndereco());
            stm.setString(7, obj.getCidade());
            stm.setString(8, obj.getUf());
            stm.setString(9, obj.getCep());
            stm.setString(10, obj.getBairro());
            stm.setInt(11, obj.getId());
            
            stm.execute();
            stm.close();
            
            JOptionPane.showMessageDialog(null, "Cadastro alterado com sucesso");
            
        } catch (Exception e) {
            
            JOptionPane.showMessageDialog(null, "Erro: " + e);
        }
    }
    
    public void deleteCliente(Clientes obj){
        
        try {
            String sql = "delete from clientes where id=?";
            
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setInt(1, obj.getId());
            
            stm.execute();
            stm.close();
            
            JOptionPane.showMessageDialog(null, "Excluido");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro: " + e);
        }
    }
    
    public List<Clientes> listarClientes(){
        try {
            List<Clientes> lista = new ArrayList<>();
            
            String sql = "select * from clientes";
            
            PreparedStatement stm = con.prepareStatement(sql);
            ResultSet rs = stm.executeQuery();
            
            
            while (rs.next()){
                Clientes obj = new Clientes();
                
            stm.setString(1, obj.getNome());
            stm.setString(2, obj.getCpf());
            stm.setString(3, obj.getContato());
            stm.setString(4, obj.getEmail());
            stm.setString(5, obj.getData());
            stm.setString(6, obj.getEndereco());
            stm.setString(7, obj.getCidade());
            stm.setString(8, obj.getUf());
            stm.setString(9, obj.getCep());
            stm.setString(10, obj.getBairro());
                
                lista.add(obj);
                     
            }
            
            return lista;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro" + e);
            return null;
        }
    }
    
    public List<Clientes> buscarClientePorNome(String nome){
        try {
            List<Clientes> lista = new ArrayList<>();
            
            String sql = "select * from clientes where nome like  ?";
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, nome);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()){
                Clientes obj = new Clientes();
                
                obj.setId(rs.getInt("id"));
                obj.setNome(rs.getString("nome"));
                obj.setCpf(rs.getString("cpf"));
                obj.setContato(rs.getString("contato"));
                obj.setEmail(rs.getString("email"));
                obj.setCep(rs.getString("data"));
                obj.setEndereco(rs.getString("endereco"));
                obj.setCidade(rs.getString("cidade"));
                obj.setCep(rs.getString("uf"));
                obj.setCep(rs.getString("cep"));
                obj.setBairro(rs.getString("bairro"));
                
                lista.add(obj);
            }
            return lista;
        } catch (Exception e) {
            
            JOptionPane.showMessageDialog(null,"Erro " + e);
            return null;
        }
        
    }
    
    
}
