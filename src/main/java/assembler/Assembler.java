package assembler;


import spring.ChangePasswordService;
import spring.MemberDao;
import spring.MemberRegisterService;

public class Assembler {	// 조립기

	private MemberDao memberDao;
	private MemberRegisterService regSvc;
	private ChangePasswordService pwdSvc;
	
	public Assembler() {
		memberDao = new MemberDao();	// 의존 대상 생성
		regSvc = new MemberRegisterService(memberDao);	// 의존주입
		pwdSvc = new ChangePasswordService();
		pwdSvc.setMemberDao(memberDao);
	}
	
	public MemberDao getMemberDao() {
		return memberDao;
	}
	
	public MemberRegisterService getMemberRegisterService() { 	// 생성자를 통해 MemberDao 객체를 주입
		return regSvc;
	}
	
	public ChangePasswordService getChangePasswordService() {	// 세터를 통해 주입받는다.
		return pwdSvc;
	}
}
