package org.library.repository;

import org.library.model.MemberModel;

public class MemberRepositoryImpl implements MemberRepository{

	private MemberModel memDatabase[];
	private static int index = 0;
	
	public MemberRepositoryImpl(){
		memDatabase = new MemberModel[3];
	}
	@Override
	public boolean isAddNewMember(MemberModel model) {
		if(index < 3) {
			model.setId(index+1);   // auto incremental id
			memDatabase[index] = model;
			index = index+1;
			return true;
		}
		else {
			return false;
		}
	}
	@Override
	public MemberModel[] getAllMembers() {
		return memDatabase;
	}
}
