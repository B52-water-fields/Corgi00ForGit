import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class A00001_MainMenu{
	static int SetX;
	static int SetY;
	public static void MainMenu(int x,int y) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,700,750,"Corgiメインメニュー","");
		JLabel userinfo = B100_FrameParts.UserInfo();
		JButton exit_btn = B100_FrameParts.ExitBtn();

		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		
		JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
		main_fm.add(SnapshotBtn);
		//スナップショットボタン押下時の挙動
		SnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgiメインメニュー.png");
			}
		});
		
		main_fm.setVisible(true);
		
		//業務メニューボタン
		JButton Work_btn			=B100_FrameParts.BtnSet(	 10,40,120,20,"業務メニュー",11);
		main_fm.add(Work_btn);
		//マスタボタン
		JButton Mst_btn				=B100_FrameParts.BtnSet(	150,40,120,20,"マスタメニュー",11);
		main_fm.add(Mst_btn);
		//荷主選択ボタン
		JButton ClSelect_btn		=B100_FrameParts.BtnSet(	290,40,120,20,"荷主選択",11);
		main_fm.add(ClSelect_btn);
		//倍率変更ボタン
		JButton Magnification_btn	=B100_FrameParts.BtnSet(	430,40,120,20,"倍率変更",11);
		main_fm.add(Magnification_btn);
		//言語選択ボタン
		JButton LanguageSelect_btn	=B100_FrameParts.BtnSet(	430,65,120,20,"言語選択",11);
		main_fm.add(LanguageSelect_btn);
		
		//業務メニューボタン押下時の挙動
		Work_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				A00001_WorkMain.WorkMain(0,0);
			}
		});
		
		//マスタボタン押下時の挙動
		Mst_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				A00001_MstMain.MstMain(0,0);
			}
		});
		
		//荷主選択ボタン押下時の挙動
		ClSelect_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				
				A00000_Main.ClSelect();
			}
		});
		//倍率変更ボタン押下時の挙動
		Magnification_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				
				B100_Magnification.Magnification(0,0);
			}
		});
		
		//言語選択ボタン押下時の挙動
		LanguageSelect_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				
				B100_LanguageControl.LanguageSelect(0,0);
			}
		});

		//EXITボタン押下時の挙動
		exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				A00000_Main.EndPg();
			}
		});
	}
}