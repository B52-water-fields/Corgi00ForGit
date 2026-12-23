import java.awt.event.ActionEvent;
import java.sql.Timestamp;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class WT100_Okuridata_10_AnySomeEntry{
	//任意届先への出荷指示データを一括登録する
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	public static void OkuridataAnySomeEntry(int x,int y) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		String Nextday = B100_DateTimeControl.dtmString2(B100_DateTimeControl.ndate_after(B100_DateTimeControl.dtm()[1],1))[0];
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,1000,750,"Corgi00出荷予定一括登録（任意届先）　WT100_Okuridata_10_AnySomeEntry","SP");
		JLabel userinfo = B100_FrameParts.UserInfo();
		JButton exit_btn = B100_FrameParts.ExitBtn();
		JButton entry_btn = B100_FrameParts.EntryBtn();
		
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		main_fm.add(entry_btn);
		
		JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
		main_fm.add(SnapshotBtn);
		//スナップショットボタン押下時の挙動
		SnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00出荷予定一括登録（任意届先）.png");
			}
		});
		
		JLabel LB_PlanDate 	= B100_FrameParts.JLabelSet(  0, 40,100,20,"出荷予定日:"	,11,1);
		JLabel LB_ClWh 		= B100_FrameParts.JLabelSet(560, 40, 90,20,"担当倉庫:"		,11,1);
		JLabel LB_ClCd 		= B100_FrameParts.JLabelSet(560, 65, 90,20,"荷主CD:"		,11,1);
		
		final JFormattedTextField TB_PlanDate		= B100_FrameParts.JFormattedTextFieldSet(	100,40, 70,20,Nextday	,11,0,"YYYY/MM/DD");		//出荷予定日
		//予定日進む戻るボタン
		JButton PlanDateAfterBtn	= B100_FrameParts.BtnSet(										170,40, 40,10,"▲",6);
		JButton PlanDateBeforeBtn	= B100_FrameParts.BtnSet(										170,50, 40,10,"▼",6);
		
		final JComboBox TB_ClWh	= B100_FrameParts.JComboBoxSet(	650, 40,300,20,B100_DefaultVariable.WhList[0],11);			//担当倉庫
		final JComboBox TB_ClCd	= B100_FrameParts.JComboBoxSet(	650, 65,300,20,B100_DefaultVariable.ClList[0],11);			//荷主CD
		
		TB_ClWh.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.WhList[1],A00000_Main.ClWh,true));
		TB_ClCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.ClList[1],A00000_Main.ClCd,true));
		
		TB_ClWh.setEnabled(false);
		TB_ClCd.setEnabled(false);
		
		main_fm.add(LB_PlanDate);
		main_fm.add(LB_ClWh);
		main_fm.add(LB_ClCd);
		
		main_fm.add(TB_PlanDate);
		main_fm.add(PlanDateAfterBtn);
		main_fm.add(PlanDateBeforeBtn);
		main_fm.add(TB_ClWh);
		main_fm.add(TB_ClCd);
		
		//予定日進む戻るボタン押下事の挙動
		PlanDateAfterBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				String NowDate = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[0];
				String GetDate = TB_PlanDate.getText();
				String SetDate = NowDate;
				if(null==GetDate||"".equals(GetDate)) {
				}else {
					Timestamp WT	= B100_DateTimeControl.dtmTimestamp2(GetDate)[0];
					WT				= B100_DateTimeControl.ndate_after(WT, 1);
					SetDate			= B100_DateTimeControl.dtmString2(WT)[0];
				}
				TB_PlanDate.setText(SetDate);
			}
		});
		PlanDateBeforeBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				String NowDate = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[0];
				String GetDate = TB_PlanDate.getText();
				String SetDate = NowDate;
				if(null==GetDate||"".equals(GetDate)) {
				}else {
					Timestamp WT	= B100_DateTimeControl.dtmTimestamp2(GetDate)[0];
					WT				= B100_DateTimeControl.ndate_before(WT, 1);
					SetDate			= B100_DateTimeControl.dtmString2(WT)[0];
				}
				TB_PlanDate.setText(SetDate);
			}
		});
		
		JLabel LB_Msg		= B100_FrameParts.JLabelSet(  30,65,500,20,"バラ以外の荷主商品コードを指定する場合、荷姿数量で指定してください"		,11,0);
		JLabel LB_Msg2		= B100_FrameParts.JLabelSet(  30,85,500,20,"EX)荷主商品CD:A001-ctが、商品:CDA001　入数:6　なら予定数10は60に換算されます"		,11,0);
		LB_Msg.setForeground(B100_FrameParts.SelectColer("Red"));
		main_fm.add(LB_Msg);
		LB_Msg2.setForeground(B100_FrameParts.SelectColer("Red"));
		main_fm.add(LB_Msg2);
		
		RenewFg = true;
		main_fm.setVisible(true);
		//EXITボタン押下時の挙動
		exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WT100_OkuriHd_00_Search.OkuriHdSearch(0,0);
			}
		});
	}
}