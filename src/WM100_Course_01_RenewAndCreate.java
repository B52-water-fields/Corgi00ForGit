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
import javax.swing.table.DefaultTableModel;

public class WM100_Course_01_RenewAndCreate{
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	public static void CourseRenewAndCreate(int x,int y,String WhCd,String CourseGpCd,String CourseCd) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		
		if(null==WhCd) {WhCd="";}
		if(null==CourseGpCd) {CourseGpCd="";}
		if(null==CourseCd) {CourseCd="";}
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,550,580,"Corgi00コースマスタ登録・更新　WM100_Course_01_RenewAndCreate","");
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
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00コースマスタ登録・更新.png");
			}
		});
		main_fm.add(entry_btn);
		
		Object[] DriverSearchSubFm		= WT200_DriverSearchSubFm.DriverSearchSubFm(x+10,y+10,"");
		Object[] CourseGpMstSearchSubFm	= WT200_CourseGpMstSearchSubFm.CourseGpMstSearchSubFm(x+10,y+10,"");
		
		Object[][] RtCourseMSTRt = M100_CourseMSTRt.RtCourseMSTRt();
		
		String[][] OnePitOneDeliveryFg = {{"0:コース単位","1:1納品先1ピット"},{"0","1"}};
		
		JLabel LB_WhCd					= B100_FrameParts.JLabelSet(	  0, 50,150,20,(String)RtCourseMSTRt[M100_CourseMSTRt.ColWhCd][3]					+":",	11,1);
		JLabel LB_CourseGpCd			= B100_FrameParts.JLabelSet(	  0, 75,150,20,(String)RtCourseMSTRt[M100_CourseMSTRt.ColCourseGpCd][3]			+":",	11,1);
		JLabel LB_CourseGpName			= B100_FrameParts.JLabelSet(	  0,100,150,20,(String)RtCourseMSTRt[M100_CourseMSTRt.ColCourseGpName][3]			+":",	11,1);
		JLabel LB_CourseCd				= B100_FrameParts.JLabelSet(	  0,125,150,20,(String)RtCourseMSTRt[M100_CourseMSTRt.ColCourseCd][3]				+":",	11,1);
		JLabel LB_CourseName			= B100_FrameParts.JLabelSet(	  0,150,150,20,(String)RtCourseMSTRt[M100_CourseMSTRt.ColCourseName][3]			+":",	11,1);
		JLabel LB_DriverCd				= B100_FrameParts.JLabelSet(	  0,175,150,20,(String)RtCourseMSTRt[M100_CourseMSTRt.ColDriverCd][3]				+":",	11,1);
		JLabel LB_DriverName			= B100_FrameParts.JLabelSet(	  0,200,150,20,(String)RtCourseMSTRt[M100_CourseMSTRt.ColDriverName][3]			+":",	11,1);
		JLabel LB_DriverWhCd			= B100_FrameParts.JLabelSet(	  0,225,150,20,(String)RtCourseMSTRt[M100_CourseMSTRt.ColDriverWhCd][3]			+":",	11,1);
		JLabel LB_DriverCompanyCd		= B100_FrameParts.JLabelSet(	  0,250,150,20,(String)RtCourseMSTRt[M100_CourseMSTRt.ColDriverCompanyCd][3]		+":",	11,1);
		JLabel LB_SetBinNo				= B100_FrameParts.JLabelSet(	  0,275,150,20,(String)RtCourseMSTRt[M100_CourseMSTRt.ColSetBinNo][3]				+":",	11,1);
		JLabel LB_EntryDate				= B100_FrameParts.JLabelSet(	  0,300,150,20,(String)RtCourseMSTRt[M100_CourseMSTRt.ColEntryDate][3]			+":",	11,1);
		JLabel LB_UpdateDate			= B100_FrameParts.JLabelSet(	  0,325,150,20,(String)RtCourseMSTRt[M100_CourseMSTRt.ColUpdateDate][3]			+":",	11,1);
		JLabel LB_EntryUser				= B100_FrameParts.JLabelSet(	  0,350,150,20,(String)RtCourseMSTRt[M100_CourseMSTRt.ColEntryUser][3]			+":",	11,1);
		JLabel LB_UpdateUser			= B100_FrameParts.JLabelSet(	  0,375,150,20,(String)RtCourseMSTRt[M100_CourseMSTRt.ColUpdateUser][3]			+":",	11,1);
		JLabel LB_OnePitOneDeliveryFg	= B100_FrameParts.JLabelSet(	  0,400,150,20,(String)RtCourseMSTRt[M100_CourseMSTRt.ColOnePitOneDeliveryFg][3]	+":",	11,1);
		
		final JComboBox  TB_WhCd					= B100_FrameParts.JComboBoxSet( 				150, 50,300,20,B100_DefaultVariable.SearchWhList[0],11);
		final JTextField TB_CourseGpCd				= B100_FrameParts.JTextFieldSet(				150, 75,100,20,CourseGpCd,11,0);
		final JTextField TB_CourseGpName			= B100_FrameParts.JTextFieldSet(				150,100,200,20,"",11,0);
		final JTextField TB_CourseCd				= B100_FrameParts.JTextFieldSet(				150,125,100,20,CourseCd,11,0);
		final JTextField TB_CourseName				= B100_FrameParts.JTextFieldSet(				150,150,100,20,"",11,0);
		final JTextField TB_DriverCd				= B100_FrameParts.JTextFieldSet(				150,175,100,20,"",11,0);
		final JTextField TB_DriverName				= B100_FrameParts.JTextFieldSet(				150,200,200,20,"",11,0);
		final JComboBox  TB_DriverWhCd				= B100_FrameParts.JComboBoxSet( 				150,225,300,20,B100_DefaultVariable.SearchWhList[0],11);
		final JComboBox  TB_DriverCompanyCd			= B100_FrameParts.JComboBoxSet( 				150,250,300,20,B100_DefaultVariable.SearchShippingCompanyList[0],11);
		final JFormattedTextField TB_SetBinNo		= B100_FrameParts.JFormattedTextFieldSet(	150,275,100,20,"1",10,1,"####");
		final JFormattedTextField TB_EntryDate		= B100_FrameParts.JFormattedTextFieldSet(	150,300,200,20,"",10,0,"YYYY/MM/DD HH:MM:SS");
		final JFormattedTextField TB_UpdateDate		= B100_FrameParts.JFormattedTextFieldSet(	150,325,200,20,"",10,0,"YYYY/MM/DD HH:MM:SS");
		final JTextField TB_EntryUser				= B100_FrameParts.JTextFieldSet(				150,350,200,20,"",11,0);
		final JTextField TB_UpdateUser				= B100_FrameParts.JTextFieldSet(				150,375,200,20,"",11,0);
		final JComboBox  TB_OnePitOneDeliveryFg		= B100_FrameParts.JComboBoxSet( 				150,400,200,20,OnePitOneDeliveryFg[0],11);
		
		JButton CourseGpSearchBtn       = B100_FrameParts.BtnSet(270,75,100,20,"グループ検索",11);
		main_fm.add(CourseGpSearchBtn);
		
		JButton DriverSearchBtn       = B100_FrameParts.BtnSet(270,175,100,20,"乗務員検索",11);
		main_fm.add(DriverSearchBtn);
		
		if(!"".equals(WhCd)) {
			TB_WhCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchWhList[1],WhCd,true));
		}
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
				
				TB_WhCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchWhList[1],GetWhCd,true));
				TB_CourseGpCd.setText(GetCourseGpCd);
				TB_CourseGpName.setText(GetCourseGpName);
			}
		}
		if(!"".equals(WhCd)&&!"".equals(CourseGpCd)&&!"".equals(CourseCd)) {
			Object[][] CourseMSTRt	= CourseMSTRt(WhCd,CourseGpCd,CourseCd);
			if(1==CourseMSTRt.length) {
				String GetWhCd					= (String)CourseMSTRt[0][M100_CourseMSTRt.ColWhCd];
				String GetWHName				= (String)CourseMSTRt[0][M100_CourseMSTRt.ColWHName];
				String GetCourseGpCd			= (String)CourseMSTRt[0][M100_CourseMSTRt.ColCourseGpCd];
				String GetCourseGpName			= (String)CourseMSTRt[0][M100_CourseMSTRt.ColCourseGpName];
				String GetCourseCd				= (String)CourseMSTRt[0][M100_CourseMSTRt.ColCourseCd];
				String GetCourseName			= (String)CourseMSTRt[0][M100_CourseMSTRt.ColCourseName];
				String GetDriverWhCd			= (String)CourseMSTRt[0][M100_CourseMSTRt.ColDriverWhCd];
				String GetDriverWhName			= (String)CourseMSTRt[0][M100_CourseMSTRt.ColDriverWhName];
				String GetDriverCompanyCd		= (String)CourseMSTRt[0][M100_CourseMSTRt.ColDriverCompanyCd];
				String GetDriverCompanyName		= (String)CourseMSTRt[0][M100_CourseMSTRt.ColDriverCompanyName];
				String GetDriverCd				= (String)CourseMSTRt[0][M100_CourseMSTRt.ColDriverCd];
				String GetDriverName			= (String)CourseMSTRt[0][M100_CourseMSTRt.ColDriverName];
				int GetSetBinNo					= (int)CourseMSTRt[0][M100_CourseMSTRt.ColSetBinNo];
				String GetEntryDate				= (String)CourseMSTRt[0][M100_CourseMSTRt.ColEntryDate];
				String GetUpdateDate			= (String)CourseMSTRt[0][M100_CourseMSTRt.ColUpdateDate];
				String GetEntryUser				= (String)CourseMSTRt[0][M100_CourseMSTRt.ColEntryUser];
				String GetUpdateUser			= (String)CourseMSTRt[0][M100_CourseMSTRt.ColUpdateUser];
				int GetOnePitOneDeliveryFg		= (int)CourseMSTRt[0][M100_CourseMSTRt.ColOnePitOneDeliveryFg];
				
				TB_CourseCd.setText(GetCourseCd);
				TB_CourseName.setText(GetCourseName);
				TB_DriverCd.setText(GetDriverCd);
				TB_DriverName.setText(GetDriverName);
				TB_DriverWhCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchWhList[1],GetDriverWhCd,true));
				TB_DriverCompanyCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchShippingCompanyList[1],GetDriverCompanyCd,true));
				TB_SetBinNo.setText(""+GetSetBinNo);
				TB_EntryDate.setText(GetEntryDate);
				TB_UpdateDate.setText(GetUpdateDate);
				TB_EntryUser.setText(GetEntryUser);
				TB_UpdateUser.setText(GetUpdateUser);
				if(1==GetOnePitOneDeliveryFg) {
					TB_OnePitOneDeliveryFg.setSelectedIndex(1);
				}else {
					TB_OnePitOneDeliveryFg.setSelectedIndex(0);
				}
			}
		}
		
		TB_WhCd.setEnabled(false);
		TB_CourseGpCd.setEnabled(false);
		TB_CourseGpName.setEnabled(false);
		TB_DriverWhCd.setEnabled(false);
		TB_DriverCompanyCd.setEnabled(false);
		TB_DriverName.setEnabled(false);
		TB_EntryDate.setEnabled(false);
		TB_UpdateDate.setEnabled(false);
		TB_EntryUser.setEnabled(false);
		TB_UpdateUser.setEnabled(false);
		
		main_fm.add(LB_WhCd);
		main_fm.add(LB_CourseGpCd);
		main_fm.add(LB_CourseGpName);
		main_fm.add(LB_CourseCd);
		main_fm.add(LB_CourseName);
		main_fm.add(LB_DriverCd);
		main_fm.add(LB_DriverName);
		main_fm.add(LB_DriverWhCd);
		main_fm.add(LB_DriverCompanyCd);
		main_fm.add(LB_SetBinNo);
		main_fm.add(LB_EntryDate);
		main_fm.add(LB_UpdateDate);
		main_fm.add(LB_EntryUser);
		main_fm.add(LB_UpdateUser);
		main_fm.add(LB_OnePitOneDeliveryFg);
		
		main_fm.add(TB_WhCd);
		main_fm.add(TB_CourseGpCd);
		main_fm.add(TB_CourseGpName);
		main_fm.add(TB_CourseCd);
		main_fm.add(TB_CourseName);
		main_fm.add(TB_DriverCd);
		main_fm.add(TB_DriverName);
		main_fm.add(TB_DriverWhCd);
		main_fm.add(TB_DriverCompanyCd);
		main_fm.add(TB_SetBinNo);
		main_fm.add(TB_EntryDate);
		main_fm.add(TB_UpdateDate);
		main_fm.add(TB_EntryUser);
		main_fm.add(TB_UpdateUser);
		main_fm.add(TB_OnePitOneDeliveryFg);
		
		main_fm.setVisible(true);
		RenewFg = true;
		
		
		//登録ボタン押下時の挙動
		entry_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					String GetWhCd	= B100_DefaultVariable.SearchWhList[1][TB_WhCd.getSelectedIndex()];
					String GetCourseGpCd		= TB_CourseGpCd.getText();
					String GetCourseGpName		= TB_CourseGpName.getText();
					String GetCourseCd			= TB_CourseCd.getText();
					String GetCourseName		= TB_CourseName.getText();
					String GetDriverCd			= TB_DriverCd.getText();
					String GetDriverName		= TB_DriverName.getText();
					String GetDriverWhCd		= B100_DefaultVariable.SearchWhList[1][TB_DriverWhCd.getSelectedIndex()];
					String GetDriverCompanyCd	= B100_DefaultVariable.SearchShippingCompanyList[1][TB_DriverCompanyCd.getSelectedIndex()];
					String GetSetBinNo			= TB_SetBinNo.getText();
					int GetOnePitOneDeliveryFg	= TB_OnePitOneDeliveryFg.getSelectedIndex();
					
					ArrayList<String> ErrMsg	= ErrCheck(
							GetWhCd,
							GetCourseGpCd,
							GetCourseGpName,
							GetCourseCd,
							GetCourseName,
							GetDriverCd,
							GetDriverName,
							GetDriverWhCd,
							GetDriverCompanyCd,
							GetSetBinNo,
							GetOnePitOneDeliveryFg
							);
					if(null!=ErrMsg&&0<ErrMsg.size()) {
						String SetSt = "";
						for(int i=0;i<ErrMsg.size();i++) {
							SetSt = SetSt+ErrMsg.get(i)+"\n";
						}
						JOptionPane.showMessageDialog(null, SetSt);
					}else {
						MstEntry(
								GetWhCd,
								GetCourseGpCd,
								GetCourseGpName,
								GetCourseCd,
								GetCourseName,
								GetDriverCd,
								GetDriverName,
								GetDriverWhCd,
								GetDriverCompanyCd,
								GetSetBinNo,
								GetOnePitOneDeliveryFg
								);
						
						
						((JFrame)DriverSearchSubFm[WT200_DriverSearchSubFm.RtJFrame]).setVisible(false);
						((JFrame)DriverSearchSubFm[WT200_DriverSearchSubFm.RtJFrame]).dispose();
						
						((JFrame)CourseGpMstSearchSubFm[WT200_CourseGpMstSearchSubFm.RtJFrame]).setVisible(false);
						((JFrame)CourseGpMstSearchSubFm[WT200_CourseGpMstSearchSubFm.RtJFrame]).dispose();
						
						SetX=main_fm.getX();
						SetY=main_fm.getY();

						main_fm.setVisible(false);
						main_fm.dispose();
						
						CourseRenewAndCreate(0,0,GetWhCd,GetCourseGpCd,GetCourseCd);
					}
					
					RenewFg = true;
				}
			}
		});
		
		CourseGpSearchBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					((JFrame)CourseGpMstSearchSubFm[WT200_CourseGpMstSearchSubFm.RtJFrame]).setVisible(true);
					RenewFg = true;
				}
			}
		});
		
		DriverSearchBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					((JFrame)DriverSearchSubFm[WT200_DriverSearchSubFm.RtJFrame]).setVisible(true);
					RenewFg = true;
				}
			}
		});
		
		((JButton)CourseGpMstSearchSubFm[WT200_CourseGpMstSearchSubFm.EntryBtn]).addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int RowCount = ((DefaultTableModel)CourseGpMstSearchSubFm[WT200_CourseGpMstSearchSubFm.RtDefaultTableModel]).getRowCount();
					
					String GetCourseWhCd		= "";
					String GetCourseGpCd		= "";
					String GetCourseGpName		= "";
					
					for(int i=0;i<RowCount;i++) {
						boolean Fg = (boolean)((DefaultTableModel)CourseGpMstSearchSubFm[WT200_CourseGpMstSearchSubFm.RtDefaultTableModel]).getValueAt(i, 0);
						if(Fg){
							GetCourseWhCd		= ""+((DefaultTableModel)CourseGpMstSearchSubFm[WT200_CourseGpMstSearchSubFm.RtDefaultTableModel]).getValueAt(i, 1+M100_CourseGlpMSTRt.ColWhCd);
							GetCourseGpCd		= ""+((DefaultTableModel)CourseGpMstSearchSubFm[WT200_CourseGpMstSearchSubFm.RtDefaultTableModel]).getValueAt(i, 1+M100_CourseGlpMSTRt.ColCourseGpCd);
							GetCourseGpName		= ""+((DefaultTableModel)CourseGpMstSearchSubFm[WT200_CourseGpMstSearchSubFm.RtDefaultTableModel]).getValueAt(i, 1+M100_CourseGlpMSTRt.ColCourseGpName);
						}
					}
					((JFrame)CourseGpMstSearchSubFm[WT200_CourseGpMstSearchSubFm.RtJFrame]).setVisible(false);
					
					if("".equals(GetCourseWhCd)) {
						TB_WhCd.setSelectedIndex(0);
					}else {
						TB_WhCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchWhList[1],GetCourseWhCd,true));
					}
					TB_CourseGpCd.setText(GetCourseGpCd);
					TB_CourseGpName.setText(GetCourseGpName);
					
					RenewFg = true;
				}
			}
		});
		
		((JButton)DriverSearchSubFm[WT200_DriverSearchSubFm.EntryBtn]).addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int RowCount = ((DefaultTableModel)DriverSearchSubFm[WT200_ItemSearchSubFm.RtDefaultTableModel]).getRowCount();
					String GetDriverCd				= "";
					String GetDriverName			= "";
					String GetDriverWhCd			= "";
					String GetDriverCompanyCd		= "";
					
					for(int i=0;i<RowCount;i++) {
						boolean Fg = (boolean)((DefaultTableModel)DriverSearchSubFm[WT200_ItemSearchSubFm.RtDefaultTableModel]).getValueAt(i, 0);
						if(Fg){
							GetDriverCd				= ""+((DefaultTableModel)DriverSearchSubFm[WT200_ItemSearchSubFm.RtDefaultTableModel]).getValueAt(i, 1+M100_UserMstRt.ColUserCd);
							GetDriverName			= ""+((DefaultTableModel)DriverSearchSubFm[WT200_ItemSearchSubFm.RtDefaultTableModel]).getValueAt(i, 1+M100_UserMstRt.ColUserName01);
							GetDriverWhCd			= ""+((DefaultTableModel)DriverSearchSubFm[WT200_ItemSearchSubFm.RtDefaultTableModel]).getValueAt(i, 1+M100_UserMstRt.ColWHCD);
							GetDriverCompanyCd		= ""+((DefaultTableModel)DriverSearchSubFm[WT200_ItemSearchSubFm.RtDefaultTableModel]).getValueAt(i, 1+M100_UserMstRt.ColShippingCompanyCd);
						}
					}
					((JFrame)DriverSearchSubFm[WT200_DriverSearchSubFm.RtJFrame]).setVisible(false);
					
					TB_DriverCd.setText(GetDriverCd);
					TB_DriverName.setText(GetDriverName);
					if("".equals(GetDriverWhCd)) {
						TB_DriverWhCd.setSelectedIndex(0);
					}else {
						TB_DriverWhCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchWhList[1],GetDriverWhCd,true));
					}
					if("".equals(GetDriverCompanyCd)) {
						TB_DriverCompanyCd.setSelectedIndex(0);
					}else {
						TB_DriverCompanyCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchShippingCompanyList[1],GetDriverCompanyCd,true));
					}
					
					RenewFg = true;
				}
			}
		});
		
		//EXITボタン押下時の挙動
		exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				((JFrame)DriverSearchSubFm[WT200_DriverSearchSubFm.RtJFrame]).setVisible(false);
				((JFrame)DriverSearchSubFm[WT200_DriverSearchSubFm.RtJFrame]).dispose();
				
				((JFrame)CourseGpMstSearchSubFm[WT200_CourseGpMstSearchSubFm.RtJFrame]).setVisible(false);
				((JFrame)CourseGpMstSearchSubFm[WT200_CourseGpMstSearchSubFm.RtJFrame]).dispose();
				
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WM100_Course_00_Search.CourseSearch(0, 0);
			}
		});
	}
	
	private static void MstEntry(
			String GetWhCd,
			String GetCourseGpCd,
			String GetCourseGpName,
			String GetCourseCd,
			String GetCourseName,
			String GetDriverCd,
			String GetDriverName,
			String GetDriverWhCd,
			String GetDriverCompanyCd,
			String GetSetBinNo,
			int GetOnePitOneDeliveryFg
			) {
		GetWhCd				= B100_TextControl.Trim(GetWhCd);
		GetCourseGpCd		= B100_TextControl.Trim(GetCourseGpCd);
		GetCourseGpName		= B100_TextControl.Trim(GetCourseGpName);
		GetCourseCd			= B100_TextControl.Trim(GetCourseCd);
		GetCourseName		= B100_TextControl.Trim(GetCourseName);
		GetDriverCd			= B100_TextControl.Trim(GetDriverCd);
		GetDriverName		= B100_TextControl.Trim(GetDriverName);
		GetDriverWhCd		= B100_TextControl.Trim(GetDriverWhCd);
		GetDriverCompanyCd	= B100_TextControl.Trim(GetDriverCompanyCd);
		GetSetBinNo			= B100_TextControl.num_only_String(GetSetBinNo);
		if("".equals(GetSetBinNo)) {GetSetBinNo	= "1";}
		
		
		String now_dtm = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1];
		String tgt_table = "KM0123_CourseMST";
		String TgtDB = "NYANKO";
		int non_msg_fg = 1;
		
		Object[][] SetString	={
				 {"WhCd"					,"1"	,"1"	,"Key"	,GetWhCd}				//出荷倉庫コード
				,{"CourseGpCd"				,"1"	,"1"	,"Key"	,GetCourseGpCd}			//コースグループコード
				,{"CourseCd"				,"1"	,"1"	,"Key"	,GetCourseCd}			//コースCd
				,{"CourseName"				,"1"	,"1"	,""		,GetCourseName}			//コース名
				,{"DriverWhCd"				,"1"	,"1"	,""		,GetDriverWhCd}			//倉庫コード
				,{"DriverCompanyCd"			,"1"	,"1"	,""		,GetDriverCompanyCd}	//運送会社CD
				,{"DriverCd"				,"1"	,"1"	,""		,GetDriverCd}			//乗務員CD
				,{"SetBinNo"				,"1"	,"1"	,""		,GetSetBinNo}			//二次配車時にセットする便NO
				,{"EntryDate"				,"1"	,"0"	,""		,now_dtm}				//登録日
				,{"UpdateDate"				,"1"	,"1"	,""		,now_dtm}				//更新日
				,{"EntryUser"				,"1"	,"0"	,""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}	//登録者
				,{"UpdateUser"				,"1"	,"1"	,""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}	//更新者
				,{"OnePitOneDeliveryFg"		,"1"	,"1"	,""		,""+GetOnePitOneDeliveryFg}	//ピット割付フラグ
				};
		A100_InsertUpdateSQL.InsertUpdateOneRecord(SetString,tgt_table,TgtDB,non_msg_fg);
	}
	
	
	private static ArrayList<String> ErrCheck(
			String GetWhCd,
			String GetCourseGpCd,
			String GetCourseGpName,
			String GetCourseCd,
			String GetCourseName,
			String GetDriverCd,
			String GetDriverName,
			String GetDriverWhCd,
			String GetDriverCompanyCd,
			String GetSetBinNo,
			int GetOnePitOneDeliveryFg
			){
		ArrayList<String> ErrMsg = new ArrayList<String>();
		
		GetWhCd				= B100_TextControl.Trim(GetWhCd);
		GetCourseGpCd		= B100_TextControl.Trim(GetCourseGpCd);
		GetCourseGpName		= B100_TextControl.Trim(GetCourseGpName);
		GetCourseCd			= B100_TextControl.Trim(GetCourseCd);
		GetCourseName		= B100_TextControl.Trim(GetCourseName);
		GetDriverCd			= B100_TextControl.Trim(GetDriverCd);
		GetDriverName		= B100_TextControl.Trim(GetDriverName);
		GetDriverWhCd		= B100_TextControl.Trim(GetDriverWhCd);
		GetDriverCompanyCd	= B100_TextControl.Trim(GetDriverCompanyCd);
		GetSetBinNo			= B100_TextControl.Trim(GetSetBinNo);
		
		if("".equals(GetWhCd)) {
			ErrMsg.add("出荷倉庫コードの選択は必須です");
		}
		if("".equals(GetCourseGpCd)) {
			ErrMsg.add("コースグループの指定は必須です");
		}
		if("".equals(GetCourseCd)) {
			ErrMsg.add("コースCDの設定は必須です");
		}
		if("".equals(GetCourseName)) {
			ErrMsg.add("コース名の設定は必須です");
		}
		
		Object[][] CourseGlpMSTRt = CourseGlpMSTRt(GetWhCd,GetCourseGpCd);
		if(1==CourseGlpMSTRt.length) {
			
		}else {
			ErrMsg.add("コースグループが特定できません");
		}
		
		return ErrMsg;
	}
	
	
	private static Object[][] CourseGlpMSTRt(
			String WhCd,
			String CourseGpCd
			){
		ArrayList<String>SearchWhCd				= new ArrayList<String>();
		ArrayList<String>SearchWHName			= new ArrayList<String>();
		ArrayList<String>SearchCourseGpCd		= new ArrayList<String>();
		ArrayList<String>SearchCourseGpName		= new ArrayList<String>();
		ArrayList<String>SearchEntryDateStr		= new ArrayList<String>();
		ArrayList<String>SearchEntryDateEnd		= new ArrayList<String>();
		ArrayList<String>SearchUpdateDateStr	= new ArrayList<String>();
		ArrayList<String>SearchUpdateDateEnd	= new ArrayList<String>();
		boolean AllSearch = false;
		
		WhCd		= B100_TextControl.Trim(WhCd);
		CourseGpCd	= B100_TextControl.Trim(CourseGpCd);
		
		if(!"".equals(WhCd)&&!"".equals(CourseGpCd)) {
			SearchWhCd.add(WhCd);
			SearchCourseGpCd.add(CourseGpCd);
		}
		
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
	
	
	private static Object[][] CourseMSTRt(
			String WhCd,
			String CourseGpCd,
			String CourseCd
			){
		ArrayList<String>SearchWhCd					= new ArrayList<String>();
		ArrayList<String>SearchWHName				= new ArrayList<String>();
		ArrayList<String>SearchCourseGpCd			= new ArrayList<String>();
		ArrayList<String>SearchCourseGpName			= new ArrayList<String>();
		ArrayList<String>SearchCourseCd				= new ArrayList<String>();
		ArrayList<String>SearchCourseName			= new ArrayList<String>();
		ArrayList<String>SearchDriverWhCd			= new ArrayList<String>();
		ArrayList<String>SearchDriverWhName			= new ArrayList<String>();
		ArrayList<String>SearchDriverCompanyCd		= new ArrayList<String>();
		ArrayList<String>SearchDriverCompanyName	= new ArrayList<String>();
		ArrayList<String>SearchDriverCd				= new ArrayList<String>();
		ArrayList<String>SearchDriverName			= new ArrayList<String>();
		ArrayList<Integer>SearchSetBinNo			= new ArrayList<Integer>();
		ArrayList<String>SearchEntryDateStr			= new ArrayList<String>();
		ArrayList<String>SearchEntryDateEnd			= new ArrayList<String>();
		ArrayList<String>SearchUpdateDateStr		= new ArrayList<String>();
		ArrayList<String>SearchUpdateDateEnd		= new ArrayList<String>();
		boolean AllSearch	= false;
		
		WhCd		= B100_TextControl.Trim(WhCd);
		CourseGpCd	= B100_TextControl.Trim(CourseGpCd);
		CourseCd	= B100_TextControl.Trim(CourseCd);
		
		if(!"".equals(WhCd)&&!"".equals(CourseGpCd)&&!"".equals(CourseCd)) {
			SearchWhCd.add(WhCd);
			SearchCourseGpCd.add(CourseGpCd);
			SearchCourseCd.add(CourseCd);
		}
		
		Object[][] CourseMSTRt	= M100_CourseMSTRt.CourseMSTRt(
				SearchWhCd
				,SearchWHName
				,SearchCourseGpCd
				,SearchCourseGpName
				,SearchCourseCd
				,SearchCourseName
				,SearchDriverWhCd
				,SearchDriverWhName
				,SearchDriverCompanyCd
				,SearchDriverCompanyName
				,SearchDriverCd
				,SearchDriverName
				,SearchSetBinNo
				,SearchEntryDateStr
				,SearchEntryDateEnd
				,SearchUpdateDateStr
				,SearchUpdateDateEnd
				,AllSearch);
		
		return CourseMSTRt;
	}
	
	
}