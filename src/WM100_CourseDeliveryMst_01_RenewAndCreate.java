import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class WM100_CourseDeliveryMst_01_RenewAndCreate{
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	public static void CourseDeliveryMstRenewAndCreate(int x,int y,String WhCd,String CourseGpCd,String CourseCd) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		
		if(null==WhCd||"".equals(WhCd)	) {WhCd 		= A00000_Main.ClWh;}
		if(null==CourseGpCd				) {CourseGpCd	= "";}
		if(null==CourseCd				) {CourseCd		= "";}
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,550,780,"Corgi00コース届先マスタ登録・更新　WM100_CourseDeliveryMst_01_RenewAndCreate","");
		JLabel userinfo = B100_FrameParts.UserInfo();
		JButton exit_btn = B100_FrameParts.ExitBtn();
		JButton entry_btn = B100_FrameParts.EntryBtn();
		
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		main_fm.add(entry_btn);
		
		//EXITボタン押下時の挙動
		exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WM100_CourseDeliveryMst_00_Search.CourseDeliveryMstSearch(0, 0);
			}
		});
	}
}