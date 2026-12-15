package com.report.runner;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import com.report.entity.CitizenPlan;
import com.report.repository.CitizenPlanRepo;

@Component
public class DataLoader implements ApplicationRunner{

	@Autowired
	private CitizenPlanRepo repo;
	
	public void run(ApplicationArguments args)throws Exception
	{
		repo.deleteAll();
		
		CitizenPlan c1=new CitizenPlan();
		c1.setCitizenName("john");
		c1.setGender("Male");
		c1.setPlanName("Cash");
		c1.setPlanStatus("Terminated");
		c1.setPlanStartDate(LocalDate.now().minusMonths(4));
		c1.setPlanEndDate(LocalDate.now().plusMonths(6));
		c1.setBenefitAmt(5000.0);
		c1.setTerminateDate(LocalDate.now());
		c1.setTerminationReason("Govt Jobs");
		
		CitizenPlan c2=new CitizenPlan();
		c2.setCitizenName("smith");
		c2.setGender("Male");
		c2.setPlanName("Employment");
		c2.setPlanStatus("Denied");
		c2.setDenialReason("property Income");
		
		CitizenPlan c3=new CitizenPlan();
		c3.setCitizenName("Ram");
		c3.setGender("Male");
		c3.setPlanName("Food");
		c3.setPlanStatus("Approved");
		c3.setPlanStartDate(LocalDate.now());
		c3.setPlanEndDate(LocalDate.now().plusMonths(6));
		c3.setBenefitAmt(3000.0);
		c3.setTerminateDate(LocalDate.now());
		c3.setTerminationReason("digital");
		
		CitizenPlan c4=new CitizenPlan();
		c4.setCitizenName("mike");
		c4.setGender("Male");
		c4.setPlanName("Medical");
		c4.setPlanStatus("Terminated");
		c4.setPlanStartDate(LocalDate.now().minusMonths(4));
		c4.setPlanEndDate(LocalDate.now().plusMonths(6));
		c4.setBenefitAmt(5000.0);
		c4.setTerminateDate(LocalDate.now());
		c4.setTerminationReason("help");
		
		CitizenPlan c9=new CitizenPlan();
		c9.setCitizenName("sumitra");
		c9.setGender("Fe-male");
		c9.setPlanName("food");
		c9.setPlanStatus("Denied");
		c9.setDenialReason("Income");
		
		CitizenPlan c10=new CitizenPlan();
		c10.setCitizenName("sharmila");
		c10.setGender("Fe-Male");
		c10.setPlanName("medical");
		c10.setPlanStatus("Denied");
		c10.setDenialReason("property Income");
		
		CitizenPlan c11=new CitizenPlan();
		c11.setCitizenName("rahul");
		c11.setGender("Male");
		c11.setPlanName("Food");
		c11.setPlanStatus("Denied");
		c11.setDenialReason("property Income");
		
		CitizenPlan c5=new CitizenPlan();
		c5.setCitizenName("shyam");
		c5.setGender("Male");
		c5.setPlanName("Medical");
		c5.setPlanStatus("Terminated");
		c5.setPlanStartDate(LocalDate.now());
		c5.setPlanEndDate(LocalDate.now().plusMonths(6));
		c5.setBenefitAmt(5000.0);
		c5.setTerminateDate(LocalDate.now());
		c5.setTerminationReason("Govt Jobs");
		
		CitizenPlan c6=new CitizenPlan();
		c6.setCitizenName("sita");
		c6.setGender("Fe-Male");
		c6.setPlanName("Food");
		c6.setPlanStatus("Approved");
		c6.setPlanStartDate(LocalDate.now());
		c6.setPlanEndDate(LocalDate.now().minusMonths(6));
		c6.setBenefitAmt(5000.0);
		c6.setTerminateDate(LocalDate.now());
		c6.setTerminationReason("Govt Jobs");
		
		CitizenPlan c7=new CitizenPlan();
		c7.setCitizenName("roham");
		c7.setGender("Male");
		c7.setPlanName("Employment");
		c7.setPlanStatus("Terminated");
		c7.setPlanStartDate(LocalDate.now().minusMonths(4));
		c7.setPlanEndDate(LocalDate.now().plusMonths(6));
		c7.setBenefitAmt(3000.0);
		c7.setTerminateDate(LocalDate.now());
		c7.setTerminationReason("Govt Jobs");
		
		CitizenPlan c8=new CitizenPlan();
		c8.setCitizenName("monika");
		c8.setGender("Fe-Male");
		c8.setPlanName("Medical");
		c8.setPlanStatus("Approved");
		c8.setPlanStartDate(LocalDate.now());
		c8.setPlanEndDate(LocalDate.now().plusMonths(6));
		c8.setBenefitAmt(2000.0);
		c8.setTerminateDate(LocalDate.now());
		c8.setTerminationReason("Govt Jobs");
		
		List<CitizenPlan> list=Arrays.asList(c1,c2,c3,c4,c5,c6,c7,c8,c9,c10,c11);
		repo.saveAll(list);
	}
}
