package com.example.Proyecto;
import java.sql.Connection;   
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;


public class Pago {

	private int ID_pago;
	
	private int ID_solicitud;
	
	private int Monto;

	private String Fecha;
	
	private String Metodo_Pago;
	
	private String Url;


	
	public int getID_pago() {
		return ID_pago;
	}
	public int getID_solicitud() {
		return ID_solicitud;
	}
	public int getMonto() {
		return Monto;
	}
	public String getFecha() { 
		return Fecha;
	}
	public String getMetodo_Pago() { 
		return Metodo_Pago;
	}
	public String getUrl() { 
		return Url;
	}
	
	
	
	
	public void setID_pago (int ID_pago) {
		this.ID_pago= ID_pago;
	}
	public void setID_solicitud(int ID_solicitud) {
		this.ID_solicitud = ID_solicitud;
	}
	public void setMonto(int Monto) {
		this.Monto = Monto;
	}
	public void setFecha(String Fecha ) {
		this.Fecha = Fecha;
	}
	public void setMetodo_Pago(String Metodo_Pago ) {
		this.Metodo_Pago = Metodo_Pago;
	}
	public void setUrl(String Url ) {
		this.Url = Url;
	}
	
	/*
	txtID_pago
	txtID_solicitud
	txtMonto
	txtFecha
	txtMetodo_Pago
	txtUrl
	/*/
	
	
	
	public boolean Ingresapago() {
		Connection conexion = Conexion.conectar();
		String sql = "INSERT INTO pago (ID_pago , ID_solicitud, Monto, Fecha, Metodo_Pago, Url)"
		+ "VALUES (?, ?, ?, ?)";

		try {
			PreparedStatement consulta = conexion.prepareStatement(sql);
			consulta.setInt(1, this.ID_pago);
			consulta.setInt(2, this.ID_solicitud);
			consulta.setInt(3, this.Monto);
			consulta.setString(4, this.Fecha);
			consulta.setString(5, this.Metodo_Pago);
			consulta.setString(6, this.Url);
			int filasAfectadas = consulta.executeUpdate();

			consulta.close();
			conexion.close();
			return filasAfectadas > 0;

			
		} catch (SQLException e) {
			System.out.println("No se pudo ingresar el producto");
			e.printStackTrace();
			return false;
		}}

	public boolean Consultapago() {

		Connection conexion = Conexion.conectar();
		String sql = "SELECT * FROM pago WHERE ID_pago = ?";
		try {
			PreparedStatement consulta = conexion.prepareStatement(sql);
			consulta.setInt(1, this.ID_pago);
	
			ResultSet resultado = consulta.executeQuery();

			if (resultado.next()) {
				this.ID_pago = resultado.getInt("ID_pago");
				this.ID_solicitud = resultado.getInt("ID_solicitud");
				this.Monto = resultado.getInt("Monto");
				this.Fecha = resultado.getString("Fecha");
				this.Metodo_Pago = resultado.getString("Metodo_Pago");
				this.Url = resultado.getString("Url");

								
				conexion.close();
				return true;
			}
		} catch (SQLException e) {
			System.out.println("Error al cargar el "
					+ "");
			e.printStackTrace();
		}
		return false;
	}

	public boolean Modificapago() {
		
		Connection conexion = Conexion.conectar();
		String sql = "UPDATE pago SET ID_solicitud = ?, Monto = ?, Fecha = ?, Metodo_Pago = ?, Url = ? WHERE ID_pago = ?";
		try {
			PreparedStatement consulta = conexion.prepareStatement(sql);
			consulta.setInt(1, this.ID_solicitud);
			consulta.setInt(2, this.Monto);
			consulta.setString(3, this.Fecha);
			consulta.setString(4, this.Metodo_Pago);
			consulta.setString(5, this.Url);
			consulta.setInt(6, this.ID_pago);
			int filasAfectadas = consulta.executeUpdate();
			conexion.close();
			return filasAfectadas > 0;
			
		} catch (SQLException e) {
			System.out.println("Error al actualizar el producto");
			e.printStackTrace();
		}
		return false;

	}

	public boolean Eliminapago() {
		Connection conexion = Conexion.conectar();
		String sql = "DELETE FROM pago WHERE ID_pago = ?";
		try {
			PreparedStatement consulta = conexion.prepareStatement(sql);
			consulta.setInt(1, this.ID_pago);
			int filasAfectadas = consulta.executeUpdate();
			conexion.close();
			return filasAfectadas > 0;
		} catch (SQLException e) {
			System.out.println("Error al eliminar el producto");
			e.printStackTrace();
		}
		return false;
	}
	
}
