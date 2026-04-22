package oop_Interface;

public class FortisHospital  extends Medical implements USMedical,UKMedical,IndianMedical {
    
	static final int MIN_FEE =100;
	
	
	//US
	@Override
	public void physioServices() {
		System.out.println("FH--Phsioservices");
	}

	@Override
	public void oncologyServices() {
		System.out.println("FH--Oncologyservices");

	}

	@Override
	public void dentalServices() {
		System.out.println("FH--dentalservices");

		
	}

	
    //UK
	@Override
	public void orthoServices() {
		System.out.println("FH--orthoservices");
	}

	@Override
	public void pediaServices() {
		System.out.println("FH--pediaservices");

	}

	@Override
	public void neuroServices() {
		System.out.println("FH--neuroservices");
	}
    //India
	@Override
	public void entServices() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void cardioServices() {
		// TODO Auto-generated method stub
		
	}
	// common
	public void emergencyServices() {
		System.out.println("FH--emergencyServices");
	}

	
//	Indivual
	public void medicalTraining() {
		System.out.println("FH--MeicalTraining");
	}
	public void optservices() {
		System.out.println("FH--optservices");
		
	}
	@Override
	public void medicalRnD() {
		System.out.println("FH-- R&D");
	}
	//WHO
	@Override
	public void covidVaccination(){
		System.out.println("FH--covidvaccination");
	}

	// method hiding
	public static void printBilling() {
		System.out.println("FH -- billing");
	}
	
	// default method can be overridden in the child class with public keyword
	@Override
	public void medicalRecords() {
		System.out.println("FH -- medical records");
	}
}
