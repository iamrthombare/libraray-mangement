package org.library.repository;

import org.library.model.MemberModel;

public interface MemberRepository {
	
	public boolean isAddNewMember(MemberModel model);
	public MemberModel[] getAllMembers();
}
