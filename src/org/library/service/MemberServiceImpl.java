package org.library.service;

import org.library.model.MemberModel;
import org.library.repository.MemberRepository;
import org.library.repository.MemberRepositoryImpl;

public class MemberServiceImpl implements MemberService {

	MemberRepository memRepo = new MemberRepositoryImpl();

	@Override
	public boolean isAddNewMember(MemberModel model) {
		if (model.getDeposit() >= 1000) {
		    return memRepo.isAddNewMember(model);
		} 
		else {
		    System.out.println("Please Deposit must be greater than or equal to 1000");
		    return false;
		}
	}

	@Override
	public void showMembers() {
		MemberModel models[] = memRepo.getAllMembers();
		System.out.println("NAME\tEMAIL\t\tCONTACT\t\tDEPOSIT\tBOOKCOUNT\tCHARGES\tREMAIN DEPOSIT");
		System.out.println("--------------------------------------------------------------------------------------------------");
		for (MemberModel m : models) {
			if (m != null) {
				System.out.println(m.getName() + "\t" + m.getEmail() + "\t" + m.getContact() + "\t" + m.getDeposit()
						+ "\t" + m.getBookCount() + "\t\t" + m.getBookCharges() + "\t"+ (m.getDeposit() - m.getBookCharges()));
			}
		}
	}

}
