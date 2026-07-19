package org.library.service;

import org.library.model.MemberModel;

public interface MemberService {

	public boolean isAddNewMember(MemberModel model);
	public void showMembers();
}
