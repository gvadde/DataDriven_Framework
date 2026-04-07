package driverFactory;

import org.testng.Reporter;
import org.testng.annotations.Test;

import erp.com.pages.Customerspage;
import erp.com.pages.SuppliersPage;
import utils.Config;
import utils.ExcelUtilFile;

public class AppTest extends Config{
	String inputpath ="./DataTables/ERPData.xlsx";
	String supplieroutput ="./DataTables/supplierResults.xlsx";
	String customeroutput ="./DataTables/customerResults.xlsx";


	@Test(enabled = true)
	public void supplier_Test() throws Throwable
	{
		SuppliersPage sup = new SuppliersPage(driver);
		ExcelUtilFile xl = new ExcelUtilFile(inputpath);
		int rc = xl.rowCount("Supplierdata");
		Reporter.log("No of rows in supplier sheet  "+rc,true);
		for(int i=1;i<=rc;i++)
		{
			String sname = xl.getCellData("Supplierdata", i, 0);
			String address = xl.getCellData("Supplierdata", i, 1);
			String city = xl.getCellData("Supplierdata", i, 2);
			String country = xl.getCellData("Supplierdata", i, 3);
			String cperson = xl.getCellData("Supplierdata", i, 4);
			String pnumber = xl.getCellData("Supplierdata", i, 5);
			String email = xl.getCellData("Supplierdata", i, 6);
			String mnumber = xl.getCellData("Supplierdata", i, 7);
			String notes = xl.getCellData("Supplierdata", i, 8);
			boolean res = sup.Erp_AddSuppier(sname, address, city, country, cperson, pnumber, email, mnumber, notes);
			if(res)
			{
				xl.setCelldata("Supplierdata", i, 9, "pass", supplieroutput);
			}
			else
			{
				xl.setCelldata("Supplierdata", i, 9, "Fail", supplieroutput);
			}
		}
	}
	@Test(enabled = false)
	public void customer_test() throws Throwable
	{
		Customerspage cus = new Customerspage(driver);
		ExcelUtilFile xl = new ExcelUtilFile(inputpath);
		int rc = xl.rowCount("customerdata");
		Reporter.log("No of rows in customer sheet  "+rc,true);
		for(int i=1;i<=rc;i++)
		{
			String cname = xl.getCellData("customerdata", i, 0);
			String address = xl.getCellData("customerdata", i, 1);
			String city = xl.getCellData("customerdata", i, 2);
			String country = xl.getCellData("customerdata", i, 3);
			String cperson = xl.getCellData("customerdata", i, 4);
			String pnumber = xl.getCellData("customerdata", i, 5);
			String email = xl.getCellData("customerdata", i, 6);
			String mnumber = xl.getCellData("customerdata", i, 7);
			String notes = xl.getCellData("customerdata", i, 8);
			boolean res = cus.Erp_Addcustomer(cname, address, city, country, cperson, pnumber, email, mnumber, notes);
			if(res)
			{
				xl.setCelldata("customerdata", i, 9, "Pass", customeroutput);
			}
			else
			{
				xl.setCelldata("customerdata", i, 9, "Fail", customeroutput);
			}
			
		}
	}
	}

