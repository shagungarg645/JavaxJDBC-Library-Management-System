package com.LibraryManagementSystem;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class BookDAO {

	public boolean addBook(Book book) throws SQLException {
		
		String query="INSERT INTO books (isbn,title,author,publisher,year_published,quantity,price) values(?,?,?,?,?,?,?)";
		
		try(Connection con=DatabaseConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(query)){
			pstmt.setString(1, book.getIsbn());
			pstmt.setString(2, book.getTitle());
			pstmt.setString(3,book.getAuthor());
			pstmt.setString(4, book.getPublisher());
			pstmt.setInt(5, book.getYearPublished());
			pstmt.setInt(6, book.getQuantity());
			pstmt.setDouble(7, book.getPrice());
			
			int rowsInserted=pstmt.executeUpdate();
			return rowsInserted>0;
			
		} catch (SQLException e) {
			System.out.println("Data not inserted.");
			return false;
		}
	}
	
	public List<Book> getAllBooks() throws SQLException{     
		List<Book> books=new ArrayList<Book>();
		String query="Select * from books order by id;";
		
		try(Connection con=DatabaseConnection.getConnection();
				Statement stmt=con.createStatement();
				ResultSet rs=stmt.executeQuery(query)){
			while(rs.next()) {  //rs.getInt(1)  rs.getString(2)
				books.add(extractBookFromResultSet(rs));
			}
		}
		catch(SQLException e) {
			System.err.println("Error Fetching books: "+e.getMessage());
		}
		return books;
	}
	
	public Book getBookById(int id) {
		String query="Select * from books where id=?";
		try(Connection con=DatabaseConnection.getConnection();
				PreparedStatement stmt=con.prepareStatement(query)){
			
			stmt.setInt(1, id);
			
			ResultSet rs=stmt.executeQuery();
			
			if(rs.next()) {
				return extractBookFromResultSet(rs);
			}
		}
		catch(SQLException e) {
			System.out.println("Cannot access book: "+e);
		}
		return null;
	}
	
	public Book extractBookFromResultSet(ResultSet rs) throws SQLException {
		Book b=new Book();
		b.setId(rs.getInt(1));
		b.setIsbn(rs.getString(2));
		b.setTitle(rs.getString(3));
		b.setAuthor(rs.getString(4));
		b.setPublisher(rs.getString(5));
		b.setYearPublished(rs.getInt(6));
		b.setQuantity(rs.getInt(7));
		b.setPrice(rs.getDouble(8));
		return b;
	}
	
	public List<Book> searchBook(String keyword){
		List<Book> books=new ArrayList<Book>();
		String query="SELECT * FROM books WHERE title LIKE ? OR author LIKE ? ORDER BY title";
		
		try(Connection con=DatabaseConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(query)){
			String search="%"+keyword+"%";
			pstmt.setString(1, search);
			pstmt.setString(2, search);
			
			ResultSet rs=pstmt.executeQuery();
			while(rs.next()) {
				books.add(extractBookFromResultSet(rs));
			}
		}
		catch(SQLException e) {
			System.out.println("Cannot access books: "+e);
		}
		return books;
	}
	
	public boolean updateBook(Book book) {
		String query="Update books set isbn=?, title=?, author=?, publisher=?, year_published=?,quantity=?,price=? where id=?";
		try(Connection con=DatabaseConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(query)){
			pstmt.setString(1, book.getIsbn());
			pstmt.setString(2, book.getTitle());
			pstmt.setString(3,book.getAuthor());
			pstmt.setString(4, book.getPublisher());
			pstmt.setInt(5, book.getYearPublished());
			pstmt.setInt(6, book.getQuantity());
			pstmt.setDouble(7, book.getPrice());
			pstmt.setInt(8, book.getId());
			
			int rowsInserted=pstmt.executeUpdate();
			return rowsInserted>0;
			
		} catch (SQLException e) {
			System.out.println("Data");
			return false;
		}
	}
	
	public boolean deleteBook(int id) {
		String query="Delete from books where id=?";
		
		try(Connection con=DatabaseConnection.getConnection();
				PreparedStatement pstmt=con.prepareStatement(query)){
			
			pstmt.setInt(1, id);
			int rowsAffected=pstmt.executeUpdate();
			return rowsAffected>0;
		}
		catch(SQLException e) {
			System.out.println("Error deleting book: "+e);
		}
		return false;
	}
	
	public double getTotalInventoryValue() {
		String query="Select SUM(quantity*price) as total from books";
		try(Connection con=DatabaseConnection.getConnection();
				Statement stmt=con.createStatement();
				ResultSet rs=stmt.executeQuery(query)){
			
			if(rs.next()) {
				return rs.getDouble("total");
			}
		} catch (SQLException e) {
			System.out.println("Data");
		}
		return 0.0;
	}
	
	public static void main(String[] args) throws SQLException {
		BookDAO s1=new BookDAO();
		Book b=new Book();
		s1.addBook(b);
		
	}
}
