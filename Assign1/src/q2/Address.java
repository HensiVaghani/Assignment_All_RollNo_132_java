/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package q2;

/**
 *
 * @author root
 */
public class Address {
      public String Name,HomeAddress,PhoneNumber,BusinessAddress,BPhoneNumber;
    public int faxNumber,CellPhone,PagerNumber;

    public Address(String Name, String HomeAddress, String PhoneNumber, String BusinessAddress, String BPhoneNumber, int faxNumber, int CellPhone, int PagerNumber) {
        this.Name = Name;
        this.HomeAddress = HomeAddress;
        this.PhoneNumber = PhoneNumber;
        this.BusinessAddress = BusinessAddress;
        this.BPhoneNumber = BPhoneNumber;
        this.faxNumber = faxNumber;
        this.CellPhone = CellPhone;
        this.PagerNumber = PagerNumber;
    }
    
    public String getName()
    {
        return Name;
    }
    
    public void setName(String Name)
    {
        this.Name = Name;
    }
    
    public String getHomeAddress()
    {
        return HomeAddress;
    }
    
    public void setHomeAddress(String HomeAddress)
    {
        this.HomeAddress = HomeAddress;
    }
    
    public String getPhoneNumber()
    {
        return PhoneNumber;
    }
    
    public void setPhoneNumber(String PhoneNumber)
    {
        this.PhoneNumber = PhoneNumber;
    }
    
    public String getBusinessAddress()
    {
        return BusinessAddress;
    }
    
    public void setBusinessAddress(String BusinessAddress)
    {
        this.BusinessAddress = BusinessAddress;
    }
    
    public String getBPhoneNumber()
    {
        return BPhoneNumber;
    }
    
    public void setBPhoneNumber(String BPhoneNumber)
    {
        this.BPhoneNumber = BPhoneNumber;
    }
    
    public int getfaxNumber()
    {
        return faxNumber;
    }
    
    public void setfaxNumber(int faxNumber)
    {
        this.faxNumber = faxNumber;
    }
    
    public int getCellPhone()
    {
        return CellPhone;
    }
    
    public void setCellPhone(int CellPhone)
    {
        this.CellPhone = CellPhone;
    }
    
    public int getPagerNumber()
    {
        return PagerNumber;
    }
    
    public void setPagerNumber(int PagerNumber)
    {
        this.PagerNumber = PagerNumber;
    }
    
    @Override
    public String toString()
    {
        return Name + HomeAddress + PhoneNumber + BusinessAddress + BPhoneNumber + CellPhone + 
                faxNumber + PagerNumber;
    }
}
