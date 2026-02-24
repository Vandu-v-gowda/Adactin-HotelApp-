package test;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseClassCBandParallel;
import pages.BookHotelPage;
import pages.LoginPage;
import pages.SearchHotelPage;
import pages.SelectHotelPage;
	@Listeners(listeners.TestListener.class)
	public class AdactinAppCBParallel extends BaseClassCBandParallel {
	  @Test
	  public void login() {
		  System.out.println("Thread ID: " + Thread.currentThread().getId());
		  LoginPage l=new LoginPage(getDriver());
		  l.enter_username("prabamahi");
		  l.enter_passwor("praba123");
		  l.login();
	 	  String expected_url="https://adactinhotelapp.com/SearchHotel.php";
		  Assert.assertEquals(expected_url,getDriver().getCurrentUrl());
	  
	      SearchHotelPage sh=new SearchHotelPage(getDriver());
		  sh.select_loc("Sydney");
		  sh.search_click();
	      String selectHotel_url="https://adactinhotelapp.com/SelectHotel.php";
		Assert.assertEquals(selectHotel_url, getDriver().getCurrentUrl());
	    SelectHotelPage hotel=new SelectHotelPage(getDriver());
		hotel.select_hotel();
		hotel.click_continue();
	      String  bookHotel_url="https://adactinhotelapp.com/BookHotel.php";
		  Assert.assertEquals(bookHotel_url, getDriver().getCurrentUrl());
	 	BookHotelPage bh=new BookHotelPage(getDriver());
		bh.enter_first_name("praba");
		bh.enter_last_name("K");
		bh.enter_address("Bangalore");
		bh.enter_credit_card_no("1343343213433432");
		bh.select_card_type("VISA");
		bh.select_month("March");
		bh.select_year("2030");
		bh.enter_cvv("5465");
		bh.click_book_now();
		bh.logout();
	  }
	}


