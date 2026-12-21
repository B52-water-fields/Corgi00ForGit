import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class WT100_AssortSet_00_Main{
	//配車コース設定
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	
	static final int ColTgtFg			= 0;
	static final int ColTgtDeliCd		= 1;
	static final int ColTgtDeliName	= 2;
	static final int ColTgtDeliAdd	= 3;
	
	public static void AssortSet(int x,int y) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		//出荷予定日と倉庫を絞り込んで対象候補絞る
		RenewFg = false;
		final JFrame main_fm = B100_FrameParts.FrameCreate(x+10,y+10,600,300,"Corgi00一時配車（コース設定）　WT100_AssortSet_00_Main","HS");
		JLabel userinfo = B100_FrameParts.UserInfo();
		JButton exit_btn = B100_FrameParts.ExitBtn();
		
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		
		JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
		main_fm.add(SnapshotBtn);
		//スナップショットボタン押下時の挙動
		SnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00一時配車（コース設定）.png");
			}
		});
		
		
		//検索条件パネル
		JPanel PN_Search = B100_FrameParts.JPanelSet(10,40,560,200,"White");
		JLabel PN_SearchLabel = B100_FrameParts.JLabelSet(0,0,200,20,"配車対象_絞込条件",11,0);
		PN_Search.add(PN_SearchLabel);
		main_fm.add(PN_Search);
		
		RenewFg = true;
		main_fm.setVisible(true);
		//EXITボタン押下時の挙動
		exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();
				
				main_fm.setVisible(false);
				main_fm.dispose();
				A00001_WorkMain.WorkMain(0,0);
			}
		});

	}
	
	
	private static void TgtSelect(int x,int y) {
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,1200,770,"Corgi00一時配車（コース設定）　WT100_AssortSet_00_Main","HS");
		JLabel userinfo = B100_FrameParts.UserInfo();
		JButton exit_btn = B100_FrameParts.ExitBtn();
		
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		
		JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
		main_fm.add(SnapshotBtn);
		//スナップショットボタン押下時の挙動
		SnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00一時配車（コース設定）.png");
			}
		});
		
		//検索条件パネル
		JPanel PN_Search = B100_FrameParts.JPanelSet(10,40,1160,250,"White");
		JLabel PN_SearchLabel = B100_FrameParts.JLabelSet(0,0,200,20,"配車対象_絞込条件",11,0);
		PN_Search.add(PN_SearchLabel);
		main_fm.add(PN_Search);
		
		//Definitionは一旦動くもの作ってから考えるので後回し
		
		JLabel LB_SearchPlanDate		= B100_FrameParts.JLabelSet(  0, 25,100,20,"出荷予定日:"		,11,1);
		JLabel LB_SearchWhCd			= B100_FrameParts.JLabelSet(  0, 50,100,20,"出荷倉庫:"			,11,1);
		JLabel LB_SearchClGp			= B100_FrameParts.JLabelSet(  0, 75,100,20,"荷主グループ:"		,11,1);
		JLabel LB_SearchClCd			= B100_FrameParts.JLabelSet(  0,100,100,20,"荷主:"				,11,1);
		
		RenewFg = true;
		main_fm.setVisible(true);
		
		//EXITボタン押下時の挙動
		exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();
				
				main_fm.setVisible(false);
				main_fm.dispose();
				A00001_WorkMain.WorkMain(0,0);
			}
		});
	}
}