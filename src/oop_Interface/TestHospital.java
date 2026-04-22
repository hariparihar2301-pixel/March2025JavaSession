package oop_Interface;

public class TestHospital {

	public static void main(String[] args) {
      FortisHospital fh = new FortisHospital();
      fh.physioServices();
      fh.oncologyServices();
      fh.dentalServices();
      fh.cardioServices();
      fh.entServices();
      fh.pediaServices();
      fh.neuroServices();
      fh.orthoServices();
      fh.medicalTraining();
      fh.optservices();
      fh.emergencyServices();
      
      fh.medicalRnD();
      Medical.medicalNews();
      fh.covidVaccination();
      
            System.out.println(USMedical.MIN_FEE);// 10 // fh.MIN_FEE can not be used as it is final and static and accessed only through interface or class name
    		System.out.println(FortisHospital.MIN_FEE);//100 // class name se access kiya ja rha hai
    		System.out.println(USMedical.MIN_FEE);
    		
    		
    		USMedical.printBilling();// static method will be called using interface name
    		FortisHospital.printBilling();//
    		fh.medicalRecords();
    		
    		
    		 //child class object can be referred by parent interface ref variable
    		//Top Casting
    		USMedical us = new FortisHospital();
    		us.physioServices();
    		us.oncologyServices();
    		us.dentalServices();
    		us.emergencyServices();
    		us.covidVaccination();
    		
    		
    		
    		// interface to interface method access
    		// using interface to interface casting
    		// us---->uk
    		UKMedical ukm = (UKMedical)us;
    		ukm.orthoServices();
    		ukm.pediaServices();
    		
    		// us ---.->in
    		IndianMedical in = (IndianMedical)us;
            in.entServices();
    		
    		UKMedical uk = new FortisHospital();
    		uk.pediaServices();
    		uk.neuroServices();
    		
    		
    		
    				
    				
    				
    				
    				
    				
    				
    				
    				
    				
    				
    				
    				
    				
    				
    				
    				
    				
    		
    		
      
	}

}
