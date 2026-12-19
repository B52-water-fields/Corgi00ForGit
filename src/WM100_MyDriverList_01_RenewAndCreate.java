import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class WM100_MyDriverList_01_RenewAndCreate{
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	static boolean EntryCheck;
	public static void MyDriverListRenewAndCreate(int x,int y,String MyDriverListCd,String MyDriverCd) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		EntryCheck	= false;
		
		if(null==MyDriverListCd			) {MyDriverListCd	= "";}
		if(null==MyDriverCd				) {MyDriverCd		= "";}
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,1160,780,"Corgi00俺の構成員登録・更新　WM100_MyDriverList_01_RenewAndCreate","");
		JLabel userinfo = B100_FrameParts.UserInfo();
		JButton exit_btn = B100_FrameParts.ExitBtn();
		JButton entry_btn = B100_FrameParts.EntryBtn();
		
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		main_fm.add(entry_btn);
		
		main_fm.setVisible(true);
		RenewFg=true;
		
		//EXITボタン押下時の挙動
		exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				boolean KickFg = true;
				if(EntryCheck) {
					KickFg = false;
					int option = JOptionPane.showConfirmDialog(null, "修正中ですが変更内容破棄します？","更新確認", JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE);
					if (option == JOptionPane.YES_OPTION){
						KickFg = true;
					}else {
						
					}
				}
				if(KickFg) {
					
					SetX=main_fm.getX();
					SetY=main_fm.getY();
	
					main_fm.setVisible(false);
					main_fm.dispose();
					WM100_MyDriverList_00_Search.MyDriverListSearch(0, 0);
				}
			}
		});
	}
}