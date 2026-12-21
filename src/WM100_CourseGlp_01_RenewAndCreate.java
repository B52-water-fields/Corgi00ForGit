import java.awt.event.ActionEvent;
import java.util.ArrayList;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class WM100_CourseGlp_01_RenewAndCreate{
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	public static void CourseGlpRenewAndCreate(int x,int y,String WhCd,String CourseGpCd) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		
		if(null==WhCd||"".equals(WhCd)	) {WhCd 		= A00000_Main.ClWh;}
		if(null==CourseGpCd				) {CourseGpCd	= "";}
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,550,780,"Corgi00コースグループマスタ登録・更新　WM100_CourseGlp_01_RenewAndCreate","");
		JLabel userinfo = B100_FrameParts.UserInfo();
		JButton exit_btn = B100_FrameParts.ExitBtn();
		JButton entry_btn = B100_FrameParts.EntryBtn();
		
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		
		JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
		main_fm.add(SnapshotBtn);
		//スナップショットボタン押下時の挙動
		SnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00コースグループマスタ登録・更新.png");
			}
		});
		main_fm.add(entry_btn);
		
		Object[][] RtCourseGlpMSTRt	= M100_CourseGlpMSTRt.RtCourseGlpMSTRt();
		
		JLabel LB_WhCd			= B100_FrameParts.JLabelSet(  0, 50,150,20,(String)RtCourseGlpMSTRt[M100_CourseGlpMSTRt.ColWhCd][3]			+":",	11,1);
		JLabel LB_CourseGpCd	= B100_FrameParts.JLabelSet(  0, 75,150,20,(String)RtCourseGlpMSTRt[M100_CourseGlpMSTRt.ColCourseGpCd][3]	+":",	11,1);
		JLabel LB_CourseGpName	= B100_FrameParts.JLabelSet(  0,100,150,20,(String)RtCourseGlpMSTRt[M100_CourseGlpMSTRt.ColCourseGpName][3]	+":",	11,1);
		JLabel LB_EntryDate		= B100_FrameParts.JLabelSet(  0,125,150,20,(String)RtCourseGlpMSTRt[M100_CourseGlpMSTRt.ColEntryDate][3]		+":",	11,1);
		JLabel LB_UpdateDate	= B100_FrameParts.JLabelSet(  0,150,150,20,(String)RtCourseGlpMSTRt[M100_CourseGlpMSTRt.ColUpdateDate][3]	+":",	11,1);
		JLabel LB_EntryUser		= B100_FrameParts.JLabelSet(  0,175,150,20,(String)RtCourseGlpMSTRt[M100_CourseGlpMSTRt.ColEntryUser][3]		+":",	11,1);
		JLabel LB_UpdateUser	= B100_FrameParts.JLabelSet(  0,200,150,20,(String)RtCourseGlpMSTRt[M100_CourseGlpMSTRt.ColUpdateUser][3]	+":",	11,1);
		
		final JComboBox  TB_WhCd					= B100_FrameParts.JComboBoxSet(				150, 50,300,20,B100_DefaultVariable.WhList[0],11);
		final JTextField TB_CourseGpCd				= B100_FrameParts.JTextFieldSet(				150, 75,100,20,"",11,0);
		final JTextField TB_CourseGpName			= B100_FrameParts.JTextFieldSet(				150,100,200,20,"",11,0);
		final JFormattedTextField TB_EntryDate		= B100_FrameParts.JFormattedTextFieldSet(	150,125,200,20,"",10,0,"YYYY/MM/DD HH:MM:SS");
		final JFormattedTextField TB_UpdateDate		= B100_FrameParts.JFormattedTextFieldSet(	150,150,200,20,"",10,0,"YYYY/MM/DD HH:MM:SS");
		final JTextField TB_EntryUser				= B100_FrameParts.JTextFieldSet(				150,175,200,20,"",11,0);
		final JTextField TB_UpdateUser				= B100_FrameParts.JTextFieldSet(				150,200,200,20,"",11,0);
		
		TB_WhCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.WhList[1],WhCd,true));
		TB_CourseGpCd.setToolTipText(CourseGpCd);
		
		JButton ModeChangeBtn       = B100_FrameParts.BtnSet(350, 75,100,20,"新規登録モード",9);
		
		if(!"".equals(WhCd)&&!"".equals(CourseGpCd)) {
			Object[][] CourseGlpMSTRt	= CourseGlpMSTRt(WhCd,CourseGpCd);
			if(1==CourseGlpMSTRt.length) {
				String GetWhCd			= (String)CourseGlpMSTRt[0][M100_CourseGlpMSTRt.ColWhCd];
				String GetWHName		= (String)CourseGlpMSTRt[0][M100_CourseGlpMSTRt.ColWHName];
				String GetCourseGpCd	= (String)CourseGlpMSTRt[0][M100_CourseGlpMSTRt.ColCourseGpCd];
				String GetCourseGpName	= (String)CourseGlpMSTRt[0][M100_CourseGlpMSTRt.ColCourseGpName];
				String GetEntryDate		= (String)CourseGlpMSTRt[0][M100_CourseGlpMSTRt.ColEntryDate];
				String GetUpdateDate	= (String)CourseGlpMSTRt[0][M100_CourseGlpMSTRt.ColUpdateDate];
				String GetEntryUser		= (String)CourseGlpMSTRt[0][M100_CourseGlpMSTRt.ColEntryUser];
				String GetUpdateUser	= (String)CourseGlpMSTRt[0][M100_CourseGlpMSTRt.ColUpdateUser];
				
				
				TB_WhCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.WhList[1],GetWhCd,true));
				TB_CourseGpCd.setText(GetCourseGpCd);
				TB_CourseGpName.setText(GetCourseGpName);
				TB_EntryDate.setText(GetEntryDate);
				TB_UpdateDate.setText(GetUpdateDate);
				TB_EntryUser.setText(GetEntryUser);
				TB_UpdateUser.setText(GetUpdateUser);
				
				TB_WhCd.setEnabled(false);
				TB_CourseGpCd.setEnabled(false);
				main_fm.add(ModeChangeBtn);
			}
		}

		TB_EntryDate.setEnabled(false);
		TB_UpdateDate.setEnabled(false);
		TB_EntryUser.setEnabled(false);
		TB_UpdateUser.setEnabled(false);
		
		main_fm.add(LB_WhCd);
		main_fm.add(LB_CourseGpCd);
		main_fm.add(LB_CourseGpName);
		main_fm.add(LB_EntryDate);
		main_fm.add(LB_UpdateDate);
		main_fm.add(LB_EntryUser);
		main_fm.add(LB_UpdateUser);
		
		main_fm.add(TB_WhCd);
		main_fm.add(TB_CourseGpCd);
		main_fm.add(TB_CourseGpName);
		main_fm.add(TB_EntryDate);
		main_fm.add(TB_UpdateDate);
		main_fm.add(TB_EntryUser);
		main_fm.add(TB_UpdateUser);
		
		main_fm.setVisible(true);
		
		RenewFg = true;
		
		//登録ボタン押下時の挙動
		entry_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				
				String GetWhCd  		= B100_TextControl.Trim(B100_DefaultVariable.WhList[1][TB_WhCd.getSelectedIndex()]);
				String GetCourseGpCd 	= B100_TextControl.Trim(TB_CourseGpCd.getText());
				String GetCourseGpName  = B100_TextControl.Trim(TB_CourseGpName.getText());
				
				boolean KickFg = true;
				String ErrMsg = "";
				
				
				if("".equals(GetCourseGpCd)){
					ErrMsg = ErrMsg+"コースグループコードは必須です\n";
					KickFg = false;
				}
				if("".equals(GetCourseGpName)){
					ErrMsg = ErrMsg+"コースグループコードは必須です\n";
					KickFg = false;
				}
				
				if(KickFg) {
					String now_dtm = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1];
					
					Object[][] SetString = {
								 {"WhCd"				,"1","1","Key"	,GetWhCd}
								,{"CourseGpCd"			,"1","1","Key"	,GetCourseGpCd}
								,{"CourseGpName"		,"1","1",""		,GetCourseGpName}
								,{"EntryDate"			,"1","0",""		,now_dtm}
								,{"UpdateDate"			,"1","1",""		,now_dtm}
								,{"EntryUser"			,"1","0",""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}
								,{"UpdateUser"			,"1","1",""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}
								};
					
					String tgt_table = "KM0122_CourseGlpMST";
					String TgtDB = "NYANKO";
					int non_msg_fg = 1;
					
					A100_InsertUpdateSQL.InsertUpdateOneRecord(SetString,tgt_table,TgtDB,non_msg_fg);
					
					SetX=main_fm.getX();
					SetY=main_fm.getY();
	
					main_fm.setVisible(false);
					main_fm.dispose();
					WM100_CourseGlp_01_RenewAndCreate.CourseGlpRenewAndCreate(0, 0,GetWhCd,GetCourseGpCd);
				}else {
					JOptionPane.showMessageDialog(null, ErrMsg);
				}
			}
		});
		
		//モード切替ボタン押下時の挙動
		ModeChangeBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WM100_CourseGlp_01_RenewAndCreate.CourseGlpRenewAndCreate(0, 0,"","");
			}
		});
		
		//EXITボタン押下時の挙動
		exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WM100_CourseGlp_00_Search.CourseGlpSearch(0, 0);
			}
		});
	}
	
	private static Object[][] CourseGlpMSTRt(String WhCd,String CourseGpCd){
		WhCd			= B100_TextControl.Trim(WhCd);
		CourseGpCd		= B100_TextControl.Trim(CourseGpCd);
		
		ArrayList<String>SearchWhCd				= new ArrayList<String>();
		ArrayList<String>SearchWHName			= new ArrayList<String>();
		ArrayList<String>SearchCourseGpCd		= new ArrayList<String>();
		ArrayList<String>SearchCourseGpName		= new ArrayList<String>();
		ArrayList<String>SearchEntryDateStr		= new ArrayList<String>();
		ArrayList<String>SearchEntryDateEnd		= new ArrayList<String>();
		ArrayList<String>SearchUpdateDateStr	= new ArrayList<String>();
		ArrayList<String>SearchUpdateDateEnd	= new ArrayList<String>();
		boolean AllSearch = false;
		
		if(!"".equals(WhCd)) {SearchWhCd.add(WhCd);}
		if(!"".equals(CourseGpCd)) {SearchCourseGpCd.add(CourseGpCd);}
		
		Object[][] CourseGlpMSTRt	= M100_CourseGlpMSTRt.CourseGlpMSTRt(
				SearchWhCd
				,SearchWHName
				,SearchCourseGpCd
				,SearchCourseGpName
				,SearchEntryDateStr
				,SearchEntryDateEnd
			 	,SearchUpdateDateStr
			 	,SearchUpdateDateEnd
				,AllSearch
				);
		
		return CourseGlpMSTRt;
	}
	
	
}