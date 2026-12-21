import java.awt.Font;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

public class WM100_CourseDeliveryMst_01_RenewAndCreate{
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	static boolean EntryCheck;
	
	static int ColFg			= 0;
	static int ColDeliCd		= 1;
	static int ColCourseOrder	= 2;
	static int ColDeliName		= 3;
	static int ColDeliAdd01	= 4;
	static int ColDeliAdd02	= 5;
	static int ColDeliAdd03	= 6;
	static int ColEntryDate	= 7;
	static int ColUpdateDate	= 8;
	static int ColEntryUser	= 9;
	static int ColUpdateUser	=10;
	
	public static void CourseDeliveryMstRenewAndCreate(int x,int y,String WhCd,String CourseGpCd,String CourseCd,String DeliCd) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		EntryCheck	= false;
		
		if(null==WhCd||"".equals(WhCd)	) {WhCd 		= A00000_Main.ClWh;}
		if(null==CourseGpCd				) {CourseGpCd	= "";}
		if(null==CourseCd				) {CourseCd		= "";}
		if(null==DeliCd					) {DeliCd		= "";}
		
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,1160,780,"Corgi00コース届先マスタ登録・更新　WM100_CourseDeliveryMst_01_RenewAndCreate","");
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
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00コース届先マスタ登録・更新.png");
			}
		});
		main_fm.add(entry_btn);
		
		Object[][] RtCourseDeliveryMSTRt =	M100_CourseDeliveryMSTRt.RtCourseDeliveryMSTRt();
		
		JLabel LB_WhCd					= B100_FrameParts.JLabelSet(	  0, 50,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColWhCd][3]						+":",	11,1);
		JLabel LB_CourseGpCd			= B100_FrameParts.JLabelSet(	  0, 75,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColCourseGpCd][3]				+":",	11,1);
		JLabel LB_CourseGpName			= B100_FrameParts.JLabelSet(	  0,100,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColCourseGpName][3]				+":",	11,1);
		JLabel LB_CourseCd				= B100_FrameParts.JLabelSet(	  0,125,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColCourseCd][3]					+":",	11,1);
		JLabel LB_CourseName			= B100_FrameParts.JLabelSet(	  0,150,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColCourseName][3]				+":",	11,1);
		JLabel LB_DriverWhCd			= B100_FrameParts.JLabelSet(	  0,175,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColDriverWhCd][3]				+":",	11,1);
		JLabel LB_DriverCompanyCd		= B100_FrameParts.JLabelSet(	  0,200,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColDriverCompanyCd][3]			+":",	11,1);
		JLabel LB_DriverCompanyName		= B100_FrameParts.JLabelSet(	  0,225,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColDriverCompanyName][3]		+":",	11,1);
		JLabel LB_DriverCd				= B100_FrameParts.JLabelSet(	  0,250,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColDriverCd][3]					+":",	11,1);
		JLabel LB_DriverName			= B100_FrameParts.JLabelSet(	  0,275,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColDriverName][3]				+":",	11,1);
		JLabel LB_SetBinNo				= B100_FrameParts.JLabelSet(	  0,300,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColSetBinNo][3]					+":",	11,1);
		JLabel LB_OnePitOneDeliveryFg	= B100_FrameParts.JLabelSet(	  0,325,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColOnePitOneDeliveryFg][3]		+":",	11,1);
		JLabel LB_EntryDate				= B100_FrameParts.JLabelSet(	  0,350,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColEntryDate][3]				+":",	11,1);
		JLabel LB_UpdateDate			= B100_FrameParts.JLabelSet(	  0,375,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColUpdateDate][3]				+":",	11,1);
		JLabel LB_EntryUser				= B100_FrameParts.JLabelSet(	  0,400,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColEntryUser][3]				+":",	11,1);
		JLabel LB_UpdateUser			= B100_FrameParts.JLabelSet(	  0,425,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColUpdateUser][3]				+":",	11,1);
		
		JLabel LB_DeliCd				= B100_FrameParts.JLabelSet(	  0,475,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColDeliCd][3]					+":",	11,1);
		JLabel LB_DeliName				= B100_FrameParts.JLabelSet(	  0,500,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColDeliName][3]					+":",	11,1);
		JLabel LB_DeliAdd01				= B100_FrameParts.JLabelSet(	  0,525,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColDeliAdd01][3]				+":",	11,1);
		JLabel LB_DeliAdd02				= B100_FrameParts.JLabelSet(	  0,550,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColDeliAdd02][3]				+":",	11,1);
		JLabel LB_DeliAdd03				= B100_FrameParts.JLabelSet(	  0,575,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColDeliAdd03][3]				+":",	11,1);
		JLabel LB_CourseOrder			= B100_FrameParts.JLabelSet(	  0,600,150,20,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColCourseOrder][3]				+":",	11,1);

		final JComboBox  TB_WhCd					= B100_FrameParts.JComboBoxSet( 	150, 50,300,20,B100_DefaultVariable.WhList[0],11);
		final JTextField TB_CourseGpCd				= B100_FrameParts.JTextFieldSet(	150, 75,100,20,"",11,0);
		final JTextField TB_CourseGpName			= B100_FrameParts.JTextFieldSet(	150,100,100,20,"",11,0);
		final JTextField TB_CourseCd				= B100_FrameParts.JTextFieldSet(	150,125,100,20,"",11,0);
		final JTextField TB_CourseName				= B100_FrameParts.JTextFieldSet(	150,150,300,20,"",11,0);
		final JComboBox  TB_DriverWhCd				= B100_FrameParts.JComboBoxSet( 	150,175,300,20,B100_DefaultVariable.WhList[0],11);
		final JTextField TB_DriverCompanyCd			= B100_FrameParts.JTextFieldSet(	150,200,100,20,"",11,0);
		final JTextField TB_DriverCompanyName		= B100_FrameParts.JTextFieldSet(	150,225,300,20,"",11,0);
		final JTextField TB_DriverCd				= B100_FrameParts.JTextFieldSet(	150,250,100,20,"",11,0);
		final JTextField TB_DriverName				= B100_FrameParts.JTextFieldSet(	150,275,300,20,"",11,0);
		final JTextField TB_SetBinNo				= B100_FrameParts.JTextFieldSet(	150,300, 70,20,"",11,1);
		final JTextField TB_OnePitOneDeliveryFg		= B100_FrameParts.JTextFieldSet(	150,325, 70,20,"",11,1);
		final JTextField TB_EntryDate				= B100_FrameParts.JTextFieldSet(	150,350,150,20,"",11,0);
		final JTextField TB_UpdateDate				= B100_FrameParts.JTextFieldSet(	150,375,150,20,"",11,0);
		final JTextField TB_EntryUser				= B100_FrameParts.JTextFieldSet(	150,400,300,20,"",11,0);
		final JTextField TB_UpdateUser				= B100_FrameParts.JTextFieldSet(	150,425,300,20,"",11,0);
		
		final JTextField TB_DeliCd					= B100_FrameParts.JTextFieldSet(	150,475,100,20,"",11,0);
		final JTextField TB_DeliName				= B100_FrameParts.JTextFieldSet(	150,500,300,20,"",11,0);
		final JTextField TB_DeliAdd01				= B100_FrameParts.JTextFieldSet(	150,525,300,20,"",11,0);
		final JTextField TB_DeliAdd02				= B100_FrameParts.JTextFieldSet(	150,550,300,20,"",11,0);
		final JTextField TB_DeliAdd03				= B100_FrameParts.JTextFieldSet(	150,575,300,20,"",11,0);
		final JFormattedTextField TB_CourseOrder	= B100_FrameParts.JFormattedTextFieldSet(	150,600,70,20,"",11,1,"####");
		
		JButton CourseSearchKickBtn			= B100_FrameParts.BtnSet(270,125,100,20,"コース検索",11);
		JButton NewEntryKickBtn				= B100_FrameParts.BtnSet(270,125,100,20,"新規登録モード",9);
		JButton DeliSearchKickBtn			= B100_FrameParts.BtnSet(270,475,100,20,"届先検索",11);
		JButton RenewSetBtn					= B100_FrameParts.BtnSet(270,600,100,20,"行修正反映",11);
		main_fm.add(RenewSetBtn);
		
		
		TB_WhCd.setSelectedIndex(		B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.WhList[1],WhCd,true));
		TB_DriverWhCd.setSelectedIndex(	B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.WhList[1],WhCd,true));
		
		final Object[] CourseMstSearchSubFm	= WT200_CourseMstSearchSubFm.CourseMstSearchSubFm(x+20,y+20,WhCd,CourseGpCd,"");
		final Object[] DeliveryMstSearchSubFm	= WT200_DeliveryMstSearchSubFm.DeliveryMstSearchSubFm(x+20,y+20,"","","");
		
		Object[][] CourseMSTRt	= CourseMSTRt(WhCd,CourseGpCd,CourseCd);
		if(1==CourseMSTRt.length && !"".equals(WhCd) && !"".equals(CourseGpCd) && !"".equals(CourseCd) ) {
			main_fm.add(NewEntryKickBtn);
			main_fm.add(DeliSearchKickBtn);
			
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
			
			TB_WhCd.setSelectedIndex(		B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.WhList[1],GetWhCd,true));
			TB_CourseGpCd.setText(GetCourseGpCd);
			TB_CourseGpName.setText(GetCourseGpName);
			TB_CourseCd.setText(GetCourseCd);
			TB_CourseName.setText(GetCourseName);
			TB_DriverWhCd.setSelectedIndex(		B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.WhList[1],GetDriverWhCd,true));
			TB_DriverCompanyCd.setText(GetDriverCompanyCd);
			TB_DriverCompanyName.setText(GetDriverCompanyName);
			TB_DriverCd.setText(GetDriverCd);
			TB_DriverName.setText(GetDriverName);
			TB_SetBinNo.setText(""+GetSetBinNo);
			TB_OnePitOneDeliveryFg.setText(""+GetOnePitOneDeliveryFg);
		}else {
			main_fm.add(CourseSearchKickBtn);
		}
		
		Object[][] CourseDeliveryMSTRt	= CourseDeliveryMSTRt(WhCd,CourseGpCd,CourseCd,DeliCd);
		if(1==CourseDeliveryMSTRt.length && !"".equals(WhCd) && !"".equals(CourseGpCd) && !"".equals(CourseCd) && !"".equals(DeliCd)) {
			String GetDeliCd				= (String)CourseDeliveryMSTRt[0][M100_CourseDeliveryMSTRt.ColDeliCd];				//届先Cd
			String GetDeliName				= (String)CourseDeliveryMSTRt[0][M100_CourseDeliveryMSTRt.ColDeliName];			//届先名
			String GetDeliAdd01				= (String)CourseDeliveryMSTRt[0][M100_CourseDeliveryMSTRt.ColDeliAdd01];			//届先住所01
			String GetDeliAdd02				= (String)CourseDeliveryMSTRt[0][M100_CourseDeliveryMSTRt.ColDeliAdd02];			//届先住所02
			String GetDeliAdd03				= (String)CourseDeliveryMSTRt[0][M100_CourseDeliveryMSTRt.ColDeliAdd03];			//届先住所03
			String GetEntryDate				= (String)CourseDeliveryMSTRt[0][M100_CourseDeliveryMSTRt.ColEntryDate];			//登録日
			String GetUpdateDate			= (String)CourseDeliveryMSTRt[0][M100_CourseDeliveryMSTRt.ColUpdateDate];			//更新日
			String GetEntryUser				= (String)CourseDeliveryMSTRt[0][M100_CourseDeliveryMSTRt.ColEntryUser];			//登録者
			String GetUpdateUser			= (String)CourseDeliveryMSTRt[0][M100_CourseDeliveryMSTRt.ColUpdateUser];			//更新者
			int GetCourseOrder				= (int)CourseDeliveryMSTRt[0][M100_CourseDeliveryMSTRt.ColCourseOrder];			//コース配送順序
			TB_DeliCd.setText(GetDeliCd);
			TB_DeliName.setText(GetDeliName);
			TB_DeliAdd01.setText(GetDeliAdd01);
			TB_DeliAdd02.setText(GetDeliAdd02);
			TB_DeliAdd03.setText(GetDeliAdd03);
			
			TB_EntryDate.setText(GetEntryDate);
			TB_UpdateDate.setText(GetUpdateDate);
			TB_EntryUser.setText(GetEntryUser);
			TB_UpdateUser.setText(GetUpdateUser);
			TB_CourseOrder.setText(""+GetCourseOrder);
		}
		TB_DeliCd.setBackground(B100_FrameParts.SelectColer("Entry"));
		TB_CourseOrder.setBackground(B100_FrameParts.SelectColer("Entry"));
		
		TB_WhCd.setEnabled(false);
		TB_CourseGpCd.setEnabled(false);
		TB_CourseGpName.setEnabled(false);
		TB_CourseCd.setEnabled(false);
		TB_CourseName.setEnabled(false);
		TB_DeliCd.setEnabled(false);
		TB_DeliName.setEnabled(false);
		TB_DeliAdd01.setEnabled(false);
		TB_DeliAdd02.setEnabled(false);
		TB_DeliAdd03.setEnabled(false);
		TB_DriverWhCd.setEnabled(false);
		TB_DriverCompanyCd.setEnabled(false);
		TB_DriverCompanyName.setEnabled(false);
		TB_DriverCd.setEnabled(false);
		TB_DriverName.setEnabled(false);
		TB_SetBinNo.setEnabled(false);
		TB_OnePitOneDeliveryFg.setEnabled(false);
		TB_EntryDate.setEnabled(false);
		TB_UpdateDate.setEnabled(false);
		TB_EntryUser.setEnabled(false);
		TB_UpdateUser.setEnabled(false);
		
		main_fm.add(LB_WhCd);
		main_fm.add(LB_CourseGpCd);
		main_fm.add(LB_CourseGpName);
		main_fm.add(LB_CourseCd);
		main_fm.add(LB_CourseName);
		main_fm.add(LB_DeliCd);
		main_fm.add(LB_DeliName);
		main_fm.add(LB_DeliAdd01);
		main_fm.add(LB_DeliAdd02);
		main_fm.add(LB_DeliAdd03);
		main_fm.add(LB_DriverWhCd);
		main_fm.add(LB_DriverCompanyCd);
		main_fm.add(LB_DriverCompanyName);
		main_fm.add(LB_DriverCd);
		main_fm.add(LB_DriverName);
		main_fm.add(LB_SetBinNo);
		main_fm.add(LB_OnePitOneDeliveryFg);
		main_fm.add(LB_EntryDate);
		main_fm.add(LB_UpdateDate);
		main_fm.add(LB_EntryUser);
		main_fm.add(LB_UpdateUser);
		main_fm.add(LB_CourseOrder);

		main_fm.add(TB_WhCd);
		main_fm.add(TB_CourseGpCd);
		main_fm.add(TB_CourseGpName);
		main_fm.add(TB_CourseCd);
		main_fm.add(TB_CourseName);
		main_fm.add(TB_DeliCd);
		main_fm.add(TB_DeliName);
		main_fm.add(TB_DeliAdd01);
		main_fm.add(TB_DeliAdd02);
		main_fm.add(TB_DeliAdd03);
		main_fm.add(TB_DriverWhCd);
		main_fm.add(TB_DriverCompanyCd);
		main_fm.add(TB_DriverCompanyName);
		main_fm.add(TB_DriverCd);
		main_fm.add(TB_DriverName);
		main_fm.add(TB_SetBinNo);
		main_fm.add(TB_OnePitOneDeliveryFg);
		main_fm.add(TB_EntryDate);
		main_fm.add(TB_UpdateDate);
		main_fm.add(TB_EntryUser);
		main_fm.add(TB_UpdateUser);
		main_fm.add(TB_CourseOrder);
		
		String[] columnNames = {
				 "Fg"
				,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColDeliCd][3]
				,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColCourseOrder][3]
				,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColDeliName][3]
				,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColDeliAdd01][3]
				,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColDeliAdd02][3]
				,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColDeliAdd03][3]
				,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColEntryDate][3]
				,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColUpdateDate][3]
				,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColEntryUser][3]
				,(String)RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColUpdateUser][3]
				};//表示列順の修正でここも直す必要あるのでもう少し考えたい
		//編集可能カラム1列目のみ
		final DefaultTableModel tableModel_ms = new B100_TableControl.MyTableModel00(columnNames,0);
		
		final JTable tb = new JTable(tableModel_ms);
		tb.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		tb.setRowHeight(20*A00000_Main.Mul/A00000_Main.Div);
		tb.setFont(new Font(A00000_Main.DefaultFont, Font.PLAIN, 12*A00000_Main.Mul/A00000_Main.Div));
		
		DefaultTableColumnModel columnModel
		= (DefaultTableColumnModel)tb.getColumnModel();
		
		//列幅初期設定 表示位置設定
		TableColumn column = null;
		
		column = columnModel.getColumn(ColFg);				column.setPreferredWidth( 30*A00000_Main.Mul/A00000_Main.Div);
		column = columnModel.getColumn(ColDeliCd);			column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
		column = columnModel.getColumn(ColCourseOrder);	column.setPreferredWidth( 60*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRenderer());
		column = columnModel.getColumn(ColDeliName);		column.setPreferredWidth(200*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
		column = columnModel.getColumn(ColDeliAdd01);		column.setPreferredWidth(200*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
		column = columnModel.getColumn(ColDeliAdd02);		column.setPreferredWidth(200*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
		column = columnModel.getColumn(ColDeliAdd03);		column.setPreferredWidth(200*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
		column = columnModel.getColumn(ColEntryDate);		column.setPreferredWidth(200*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
		column = columnModel.getColumn(ColUpdateDate);	column.setPreferredWidth(200*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
		column = columnModel.getColumn(ColEntryUser);		column.setPreferredWidth(200*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
		column = columnModel.getColumn(ColUpdateUser);	column.setPreferredWidth(200*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
		
		//スクロール用設定
		JScrollPane scpn = B100_FrameParts.JScrollPaneSet(500,50,600,500,tb);
		main_fm.add(scpn);
		
		B100_TableControl.AddSortOFF(tb,tableModel_ms);
		
		JLabel LB_DeleteMsg		= B100_FrameParts.JLabelSet(	500,550,150,20,"チェック行を",	11,0);
		JButton DeleteBtn		= B100_FrameParts.BtnSet(		500,570,100,20,"削除",11);
		JButton AllDeleteBtn	= B100_FrameParts.BtnSet(		1000,570,100,20,"全削除",11);
		
		main_fm.add(LB_DeleteMsg);
		main_fm.add(DeleteBtn);
		main_fm.add(AllDeleteBtn);
		
		
		if(1==CourseMSTRt.length && !"".equals(WhCd) && !"".equals(CourseGpCd) && !"".equals(CourseCd) ) {
			Object[][] CourseDeliveryMSTRtList	= CourseDeliveryMSTRt(WhCd,CourseGpCd,CourseCd,"");
			for(int i=0;i<CourseDeliveryMSTRtList.length;i++) {
				String GetWhCd					= (String)CourseDeliveryMSTRtList[i][M100_CourseDeliveryMSTRt.ColWhCd];				//出発倉庫コード
				String GetWHName				= (String)CourseDeliveryMSTRtList[i][M100_CourseDeliveryMSTRt.ColWHName];				//出荷倉庫名
				String GetCourseGpCd			= (String)CourseDeliveryMSTRtList[i][M100_CourseDeliveryMSTRt.ColCourseGpCd];			//コースグループCD
				String GetCourseGpName			= (String)CourseDeliveryMSTRtList[i][M100_CourseDeliveryMSTRt.ColCourseGpName];		//コースグループ名
				String GetCourseCd				= (String)CourseDeliveryMSTRtList[i][M100_CourseDeliveryMSTRt.ColCourseCd];			//コースCd
				String GetCourseName			= (String)CourseDeliveryMSTRtList[i][M100_CourseDeliveryMSTRt.ColCourseName];			//コース名
				String GetDeliCd				= (String)CourseDeliveryMSTRtList[i][M100_CourseDeliveryMSTRt.ColDeliCd];				//届先Cd
				String GetDeliName				= (String)CourseDeliveryMSTRtList[i][M100_CourseDeliveryMSTRt.ColDeliName];			//届先名
				String GetDriverWhCd			= (String)CourseDeliveryMSTRtList[i][M100_CourseDeliveryMSTRt.ColDriverWhCd];			//乗務員所属倉庫CD
				String GetDriverWhName			= (String)CourseDeliveryMSTRtList[i][M100_CourseDeliveryMSTRt.ColDriverWhName];		//乗務員倉庫倉庫名
				String GetDriverCompanyCd		= (String)CourseDeliveryMSTRtList[i][M100_CourseDeliveryMSTRt.ColDriverCompanyCd];	//運送会社CD
				String GetDriverCompanyName		= (String)CourseDeliveryMSTRtList[i][M100_CourseDeliveryMSTRt.ColDriverCompanyName];	//運送会社名
				String GetDriverCd				= (String)CourseDeliveryMSTRtList[i][M100_CourseDeliveryMSTRt.ColDriverCd];			//乗務員CD
				String GetDriverName			= (String)CourseDeliveryMSTRtList[i][M100_CourseDeliveryMSTRt.ColDriverName];			//乗務員名
				int GetSetBinNo					= (int)CourseDeliveryMSTRtList[i][M100_CourseDeliveryMSTRt.ColSetBinNo];				//二次配車便NO
				int GetOnePitOneDeliveryFg		= (int)CourseDeliveryMSTRtList[i][M100_CourseDeliveryMSTRt.ColOnePitOneDeliveryFg];	//ピット割付フラグ
				String GetEntryDate				= (String)CourseDeliveryMSTRtList[i][M100_CourseDeliveryMSTRt.ColEntryDate];			//登録日
				String GetUpdateDate			= (String)CourseDeliveryMSTRtList[i][M100_CourseDeliveryMSTRt.ColUpdateDate];			//更新日
				String GetEntryUser				= (String)CourseDeliveryMSTRtList[i][M100_CourseDeliveryMSTRt.ColEntryUser];			//登録者
				String GetUpdateUser			= (String)CourseDeliveryMSTRtList[i][M100_CourseDeliveryMSTRt.ColUpdateUser];			//更新者
				int GetCourseOrder				= (int)CourseDeliveryMSTRtList[i][M100_CourseDeliveryMSTRt.ColCourseOrder];			//コース配送順序
				String GetDeliAdd01				= (String)CourseDeliveryMSTRtList[i][M100_CourseDeliveryMSTRt.ColDeliAdd01];			//届先住所01
				String GetDeliAdd02				= (String)CourseDeliveryMSTRtList[i][M100_CourseDeliveryMSTRt.ColDeliAdd02];			//届先住所02
				String GetDeliAdd03				= (String)CourseDeliveryMSTRtList[i][M100_CourseDeliveryMSTRt.ColDeliAdd03];			//届先住所03
				
				Object[] SetOb	= new Object[11];
				
				SetOb[ColFg]			= false;
				SetOb[ColDeliCd]		= ""+GetDeliCd;
				SetOb[ColCourseOrder]	= ""+GetCourseOrder;
				SetOb[ColDeliName]		= ""+GetDeliName;
				SetOb[ColDeliAdd01]	= ""+GetDeliAdd01;
				SetOb[ColDeliAdd02]	= ""+GetDeliAdd02;
				SetOb[ColDeliAdd03]	= ""+GetDeliAdd03;
				SetOb[ColEntryDate]	= ""+GetEntryDate;
				SetOb[ColUpdateDate]	= ""+GetUpdateDate;
				SetOb[ColEntryUser]	= ""+GetEntryUser;
				SetOb[ColUpdateUser]	= ""+GetUpdateUser;
				if(DeliCd.equals(GetDeliCd)) {
					SetOb[ColFg]			= true;
				}
				tableModel_ms.addRow(SetOb);
			}
			if(0<CourseDeliveryMSTRtList.length) {
				B100_TableControl.AddSortON(tb,tableModel_ms);
			}
		}
		
		main_fm.setVisible(true);
		RenewFg=true;
		
		//登録ボタン押下時の挙動
		entry_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					String GetWhCd			= B100_TextControl.Trim(B100_DefaultVariable.WhList[1][TB_WhCd.getSelectedIndex()]);
					String GetCourseGpCd	= B100_TextControl.Trim(TB_CourseGpCd.getText());
					String GetCourseCd		= B100_TextControl.Trim(TB_CourseCd.getText());
					if(!"".equals(GetWhCd)&&!"".equals(GetCourseGpCd)&&!"".equals(GetCourseCd)) {
						//一旦対象のコース届け先マスタ値をデータベースから削除
						String tgt_table		= "KM0124_CourseDeliveryMST";
						String[] judg_field		= new String[3];
						String[][] judg_data	= new String[1][3];
						String TgtDB			= "NYANKO";
						
						judg_field[0]	= "WhCd";
						judg_field[1]	= "CourseGpCd";
						judg_field[2]	= "CourseCd";
						
						judg_data[0][0]	= GetWhCd;
						judg_data[0][1]	= GetCourseGpCd;
						judg_data[0][2]	= GetCourseCd;
						A100_DeleteSQL.DeleteSql(tgt_table,judg_field,judg_data,TgtDB);
						
						String now_dtm = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1];
						int RowCount = tableModel_ms.getRowCount();
						tgt_table = "KM0124_CourseDeliveryMST";
						TgtDB = "NYANKO";
						int non_msg_fg = 1;
						
						String[] SetWhCd		= new String[RowCount];	//出発倉庫コード
						String[] SetCourseGpCd	= new String[RowCount];	//コースグループコード
						String[] SetCourseCd	= new String[RowCount];	//コースCd
						String[] SetDeliCd		= new String[RowCount];	//届先Cd
						String[] SetEntryDate	= new String[RowCount];	//登録日
						String[] SetUpdateDate	= new String[RowCount];	//更新日
						String[] SetEntryUser	= new String[RowCount];	//登録者
						String[] SetUpdateUser	= new String[RowCount];	//更新者
						String[] SetCourseOrder	= new String[RowCount];	//コース配送順序
						
						for(int i=0;i<RowCount;i++) {
							String GetDeliCd		= B100_TextControl.Trim(""+tableModel_ms.getValueAt(i, ColDeliCd));
							String GetCourseOrder	= B100_TextControl.Trim(""+tableModel_ms.getValueAt(i, ColCourseOrder));
							if("".equals(GetCourseOrder)) {GetCourseOrder	= "0";}
							int WINT = B100_TextControl.TextToInt(GetCourseOrder);
							GetCourseOrder = ""+WINT;
							
							SetWhCd[i]			= GetWhCd;			//出発倉庫コード
							SetCourseGpCd[i]	= GetCourseGpCd;	//コースグループコード
							SetCourseCd[i]		= GetCourseCd;		//コースCd
							SetDeliCd[i]		= GetDeliCd;		//届先Cd
							SetEntryDate[i]		= now_dtm;			//登録日
							SetUpdateDate[i]	= now_dtm;			//更新日
							SetEntryUser[i]		= "(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName;	//登録者
							SetUpdateUser[i]	= "(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName;	//更新者
							SetCourseOrder[i]	= GetCourseOrder;	//コース配送順序
						}
						//※同一コースグループ内で届先が重複するコースの発生を避けるためにCourseCdはキーから外れます。違うコースからぶんどってくると更新になります。
						Object[][] SetString = {
								 {"WhCd"			,"1"	,"1"	,"Key"	,SetWhCd}			//出発倉庫コード
								,{"CourseGpCd"		,"1"	,"1"	,"Key"	,SetCourseGpCd}		//コースグループコード
								,{"CourseCd"		,"1"	,"1"	,""		,SetCourseCd}		//コースCd
								,{"DeliCd"			,"1"	,"1"	,"Key"	,SetDeliCd}			//届先Cd
								,{"EntryDate"		,"1"	,"1"	,""		,SetEntryDate}		//登録日
								,{"UpdateDate"		,"1"	,"1"	,""		,SetUpdateDate}		//更新日
								,{"EntryUser"		,"1"	,"1"	,""		,SetEntryUser}		//登録者
								,{"UpdateUser"		,"1"	,"1"	,""		,SetUpdateUser}		//更新者
								,{"CourseOrder"		,"1"	,"1"	,""		,SetCourseOrder}	//コース配送順序
								};
						
						A100_InsertUpdateSQL.InsertUpdateSomeRecord(SetString,tgt_table,TgtDB,non_msg_fg);
						
						((JFrame)CourseMstSearchSubFm[WT200_CourseMstSearchSubFm.RtJFrame]).setVisible(false);
						((JFrame)CourseMstSearchSubFm[WT200_CourseMstSearchSubFm.RtJFrame]).dispose();
						
						((JFrame)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtJFrame]).setVisible(false);
						((JFrame)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtJFrame]).dispose();
						
						SetX=main_fm.getX();
						SetY=main_fm.getY();
		
						main_fm.setVisible(false);
						main_fm.dispose();
						
						CourseDeliveryMstRenewAndCreate(0,0,GetWhCd,GetCourseGpCd,GetCourseCd,"");
					}
					RenewFg = true;
				}
			}
		});
		//修正反映ボタン押下時の挙動
		RenewSetBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					String GetWhCd			= B100_TextControl.Trim(B100_DefaultVariable.WhList[1][TB_WhCd.getSelectedIndex()]);
					String GetCourseGpCd	= B100_TextControl.Trim(TB_CourseGpCd.getText());
					String GetCourseCd		= B100_TextControl.Trim(TB_CourseCd.getText());
					
					String GetDeliCd		= B100_TextControl.Trim(TB_DeliCd.getText());
					String GetCourseOrder	= B100_TextControl.Trim(TB_CourseOrder.getText());
					if("".equals(GetCourseOrder)) {GetCourseOrder="0";}
					
					if(!"".equals(GetWhCd)&&!"".equals(GetCourseGpCd)&&!"".equals(GetCourseCd)&&!"".equals(GetDeliCd)) {
						int RowCount = tableModel_ms.getRowCount();
						
						for(int i=0;i<RowCount;i++) {
							tableModel_ms.setValueAt(false, i, 0);
							String SetDeliCd		= ""+tableModel_ms.getValueAt(i, ColDeliCd);
							String SetCourseOrder	= ""+tableModel_ms.getValueAt(i, ColCourseOrder);
							String SetDeliName		= ""+tableModel_ms.getValueAt(i, ColDeliName);
							String SetDeliAdd01		= ""+tableModel_ms.getValueAt(i, ColDeliAdd01);
							String SetDeliAdd02		= ""+tableModel_ms.getValueAt(i, ColDeliAdd02);
							String SetDeliAdd03		= ""+tableModel_ms.getValueAt(i, ColDeliAdd03);
							String SetEntryDate		= ""+tableModel_ms.getValueAt(i, ColEntryDate);
							String SetUpdateDate	= ""+tableModel_ms.getValueAt(i, ColUpdateDate);
							String SetEntryUser		= ""+tableModel_ms.getValueAt(i, ColEntryUser);
							String SetUpdateUser	= ""+tableModel_ms.getValueAt(i, ColUpdateUser);
							if(GetDeliCd.equals(SetDeliCd)) {
								tableModel_ms.setValueAt(true, i, 0);
								int Getint = B100_TextControl.TextToInt(GetCourseOrder);
								int Setint = B100_TextControl.TextToInt(SetCourseOrder);
								if(Getint!=Setint) {
									tableModel_ms.setValueAt(""+Getint, i, ColCourseOrder);
									EntryCheck	= true;
								}
							}
						}
					}
					
					RenewFg = true;
				}
			}
		});
		
		
		CourseSearchKickBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					((JFrame)CourseMstSearchSubFm[WT200_CourseMstSearchSubFm.RtJFrame]).setVisible(true);
					
					RenewFg = true;
				}
			}
		});
		
		((JButton)CourseMstSearchSubFm[WT200_CourseMstSearchSubFm.EntryBtn]).addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int RowCount	= ((DefaultTableModel)CourseMstSearchSubFm[WT200_CourseMstSearchSubFm.RtDefaultTableModel]).getRowCount();
					for(int i=0;i<RowCount;i++) {
						if((boolean)((DefaultTableModel)CourseMstSearchSubFm[WT200_CourseMstSearchSubFm.RtDefaultTableModel]).getValueAt(i, 0)) {
							String GetWhCd					= ""+((DefaultTableModel)CourseMstSearchSubFm[WT200_CourseMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_CourseMSTRt.ColWhCd);
							String GetWHName				= ""+((DefaultTableModel)CourseMstSearchSubFm[WT200_CourseMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_CourseMSTRt.ColWHName);
							String GetCourseGpCd			= ""+((DefaultTableModel)CourseMstSearchSubFm[WT200_CourseMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_CourseMSTRt.ColCourseGpCd);
							String GetCourseGpName			= ""+((DefaultTableModel)CourseMstSearchSubFm[WT200_CourseMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_CourseMSTRt.ColCourseGpName);
							String GetCourseCd				= ""+((DefaultTableModel)CourseMstSearchSubFm[WT200_CourseMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_CourseMSTRt.ColCourseCd);
							String GetCourseName			= ""+((DefaultTableModel)CourseMstSearchSubFm[WT200_CourseMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_CourseMSTRt.ColCourseName);
							String GetDriverWhCd			= ""+((DefaultTableModel)CourseMstSearchSubFm[WT200_CourseMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_CourseMSTRt.ColDriverWhCd);
							String GetDriverWhName			= ""+((DefaultTableModel)CourseMstSearchSubFm[WT200_CourseMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_CourseMSTRt.ColDriverWhName);
							String GetDriverCompanyCd		= ""+((DefaultTableModel)CourseMstSearchSubFm[WT200_CourseMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_CourseMSTRt.ColDriverCompanyCd);
							String GetDriverCompanyName		= ""+((DefaultTableModel)CourseMstSearchSubFm[WT200_CourseMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_CourseMSTRt.ColDriverCompanyName);
							String GetDriverCd				= ""+((DefaultTableModel)CourseMstSearchSubFm[WT200_CourseMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_CourseMSTRt.ColDriverCd);
							String GetDriverName			= ""+((DefaultTableModel)CourseMstSearchSubFm[WT200_CourseMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_CourseMSTRt.ColDriverName);
							String GetSetBinNo				= ""+((DefaultTableModel)CourseMstSearchSubFm[WT200_CourseMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_CourseMSTRt.ColSetBinNo);
							String GetEntryDate				= ""+((DefaultTableModel)CourseMstSearchSubFm[WT200_CourseMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_CourseMSTRt.ColEntryDate);
							String GetUpdateDate			= ""+((DefaultTableModel)CourseMstSearchSubFm[WT200_CourseMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_CourseMSTRt.ColUpdateDate);
							String GetEntryUser				= ""+((DefaultTableModel)CourseMstSearchSubFm[WT200_CourseMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_CourseMSTRt.ColEntryUser);
							String GetUpdateUser			= ""+((DefaultTableModel)CourseMstSearchSubFm[WT200_CourseMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_CourseMSTRt.ColUpdateUser);
							String GetOnePitOneDeliveryFg	= ""+((DefaultTableModel)CourseMstSearchSubFm[WT200_CourseMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_CourseMSTRt.ColOnePitOneDeliveryFg);
							
							((JFrame)CourseMstSearchSubFm[WT200_CourseMstSearchSubFm.RtJFrame]).setVisible(false);

							SetX=main_fm.getX();
							SetY=main_fm.getY();

							main_fm.setVisible(false);
							main_fm.dispose();
							
							CourseDeliveryMstRenewAndCreate(0,0,GetWhCd,GetCourseGpCd,GetCourseCd,"");
						}
					}
					
					RenewFg = true;
				}
			}
		});
		
		DeliSearchKickBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					((JFrame)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtJFrame]).setVisible(true);
					
					RenewFg = true;
				}
			}
		});
		
		((JButton)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.EntryBtn]).addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					
					String GetWhCd			= B100_TextControl.Trim(B100_DefaultVariable.WhList[1][TB_WhCd.getSelectedIndex()]);
					String GetCourseGpCd	= B100_TextControl.Trim(TB_CourseGpCd.getText());
					String GetCourseCd		= B100_TextControl.Trim(TB_CourseCd.getText());
								
					String GetDECD				= "";	//届先CD
					String GetDepartmentCd		= "";	//部署CD
					String GetDEName01			= "";	//届先表記名
					String GetDEName02			= "";	//届先正式名
					String GetDEName03			= "";	//届先略名
					String GetPost				= "";	//届先郵便
					String GetAdd01				= "";	//届先住所1
					String GetAdd02				= "";	//届先住所2
					String GetAdd03				= "";	//届先住所3
					String GetTel				= "";	//届先電話
					String GetFax				= "";	//届先FAX
					String GetMail				= "";	//届先MAIL
					String GetCom01				= "";	//コメント1
					String GetCom02				= "";	//コメント2
					String GetCom03				= "";	//コメント3
					String GetPrefecturesCd		= "";	//JIS県CD2桁
					String GetMunicipalityCd	= "";	//JIS市区町村CD5桁
					String GetPTMSCD			= "";	//基幹システム発着地コード
					String GetEntryDate			= "";	//データ登録日時
					String GetUpdateDate		= "";	//データ更新日時
					String GetEntryUser			= "";	//登録者コード
					String GetUpdateUser		= "";	//更新者コード
					String GetFirstClient		= "";	//登録した荷主CD
					String GetLastClient		= "";	//更新した荷主CD
					String GetDelFg				= "";	//削除区分
					String GetFirstClientName	= "";	//登録した荷主名
					String GetLastClientName	= "";	//登録した荷主名
					
					
					int RowCount	= ((DefaultTableModel)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtDefaultTableModel]).getRowCount();
					for(int i=0;i<RowCount;i++) {
						if((boolean)((DefaultTableModel)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtDefaultTableModel]).getValueAt(i, 0)) {
							GetDECD				= ""+((DefaultTableModel)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_DeliveryMstRt.ColDECD);				//届先CD
							GetDepartmentCd		= ""+((DefaultTableModel)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_DeliveryMstRt.ColDepartmentCd);		//部署CD
							GetDEName01			= ""+((DefaultTableModel)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_DeliveryMstRt.ColDEName01);			//届先表記名
							GetDEName02			= ""+((DefaultTableModel)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_DeliveryMstRt.ColDEName02);			//届先正式名
							GetDEName03			= ""+((DefaultTableModel)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_DeliveryMstRt.ColDEName03);			//届先略名
							GetPost				= ""+((DefaultTableModel)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_DeliveryMstRt.ColPost);				//届先郵便
							GetAdd01			= ""+((DefaultTableModel)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_DeliveryMstRt.ColAdd01);				//届先住所1
							GetAdd02			= ""+((DefaultTableModel)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_DeliveryMstRt.ColAdd02);				//届先住所2
							GetAdd03			= ""+((DefaultTableModel)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_DeliveryMstRt.ColAdd03);				//届先住所3
							GetTel				= ""+((DefaultTableModel)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_DeliveryMstRt.ColTel);				//届先電話
							GetFax				= ""+((DefaultTableModel)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_DeliveryMstRt.ColFax);				//届先FAX
							GetMail				= ""+((DefaultTableModel)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_DeliveryMstRt.ColMail);				//届先MAIL
							GetCom01			= ""+((DefaultTableModel)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_DeliveryMstRt.ColCom01);				//コメント1
							GetCom02			= ""+((DefaultTableModel)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_DeliveryMstRt.ColCom02);				//コメント2
							GetCom03			= ""+((DefaultTableModel)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_DeliveryMstRt.ColCom03);				//コメント3
							GetPrefecturesCd	= ""+((DefaultTableModel)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_DeliveryMstRt.ColPrefecturesCd);	//JIS県CD2桁
							GetMunicipalityCd	= ""+((DefaultTableModel)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_DeliveryMstRt.ColMunicipalityCd);	//JIS市区町村CD5桁
							GetPTMSCD			= ""+((DefaultTableModel)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_DeliveryMstRt.ColPTMSCD);			//基幹システム発着地コード
							GetEntryDate		= ""+((DefaultTableModel)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_DeliveryMstRt.ColEntryDate);		//データ登録日時
							GetUpdateDate		= ""+((DefaultTableModel)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_DeliveryMstRt.ColUpdateDate);		//データ更新日時
							GetEntryUser		= ""+((DefaultTableModel)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_DeliveryMstRt.ColEntryUser);		//登録者コード
							GetUpdateUser		= ""+((DefaultTableModel)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_DeliveryMstRt.ColUpdateUser);		//更新者コード
							GetFirstClient		= ""+((DefaultTableModel)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_DeliveryMstRt.ColFirstClient);		//登録した荷主CD
							GetLastClient		= ""+((DefaultTableModel)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_DeliveryMstRt.ColLastClient);		//更新した荷主CD
							GetDelFg			= ""+((DefaultTableModel)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_DeliveryMstRt.ColDelFg);				//削除区分
							GetFirstClientName	= ""+((DefaultTableModel)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_DeliveryMstRt.ColFirstClientName);	//登録した荷主名
							GetLastClientName	= ""+((DefaultTableModel)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtDefaultTableModel]).getValueAt(i,1+M100_DeliveryMstRt.ColLastClientName);	//登録した荷主名
						
							GetDECD				= B100_TextControl.Trim(GetDECD);				//届先CD
							GetDepartmentCd		= B100_TextControl.Trim(GetDepartmentCd);		//部署CD
							GetDEName01			= B100_TextControl.Trim(GetDEName01);			//届先表記名
							GetDEName02			= B100_TextControl.Trim(GetDEName02);			//届先正式名
							GetDEName03			= B100_TextControl.Trim(GetDEName03);			//届先略名
							GetPost				= B100_TextControl.Trim(GetPost);				//届先郵便
							GetAdd01			= B100_TextControl.Trim(GetAdd01);				//届先住所1
							GetAdd02			= B100_TextControl.Trim(GetAdd02);				//届先住所2
							GetAdd03			= B100_TextControl.Trim(GetAdd03);				//届先住所3
							GetTel				= B100_TextControl.Trim(GetTel);				//届先電話
							GetFax				= B100_TextControl.Trim(GetFax);				//届先FAX
							GetMail				= B100_TextControl.Trim(GetMail);				//届先MAIL
							GetCom01			= B100_TextControl.Trim(GetCom01);				//コメント1
							GetCom02			= B100_TextControl.Trim(GetCom02);				//コメント2
							GetCom03			= B100_TextControl.Trim(GetCom03);				//コメント3
							GetPrefecturesCd	= B100_TextControl.Trim(GetPrefecturesCd);		//JIS県CD2桁
							GetMunicipalityCd	= B100_TextControl.Trim(GetMunicipalityCd);		//JIS市区町村CD5桁
							GetPTMSCD			= B100_TextControl.Trim(GetPTMSCD);				//基幹システム発着地コード
							GetEntryDate		= B100_TextControl.Trim(GetEntryDate);			//データ登録日時
							GetUpdateDate		= B100_TextControl.Trim(GetUpdateDate);			//データ更新日時
							GetEntryUser		= B100_TextControl.Trim(GetEntryUser);			//登録者コード
							GetUpdateUser		= B100_TextControl.Trim(GetUpdateUser);			//更新者コード
							GetFirstClient		= B100_TextControl.Trim(GetFirstClient);		//登録した荷主CD
							GetLastClient		= B100_TextControl.Trim(GetLastClient);			//更新した荷主CD
							GetDelFg			= B100_TextControl.Trim(GetDelFg);				//削除区分
							GetFirstClientName	= B100_TextControl.Trim(GetFirstClientName);	//登録した荷主名
							GetLastClientName	= B100_TextControl.Trim(GetLastClientName);		//登録した荷主名
							
							((JFrame)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtJFrame]).setVisible(false);
						}
					}
					
					if(!"".equals(GetWhCd) && !"".equals(GetCourseGpCd) && !"".equals(GetCourseCd) && !"".equals(GetDECD)) {
						RowCount = tableModel_ms.getRowCount();
						boolean UnhitFg	= true;
						for(int i=0;i<RowCount;i++) {
							tableModel_ms.setValueAt(false, i, 0);
							String SetDeliCd		= ""+tableModel_ms.getValueAt(i, ColDeliCd);
							String SetCourseOrder	= ""+tableModel_ms.getValueAt(i, ColCourseOrder);
							String SetDeliName		= ""+tableModel_ms.getValueAt(i, ColDeliName);
							String SetDeliAdd01		= ""+tableModel_ms.getValueAt(i, ColDeliAdd01);
							String SetDeliAdd02		= ""+tableModel_ms.getValueAt(i, ColDeliAdd02);
							String SetDeliAdd03		= ""+tableModel_ms.getValueAt(i, ColDeliAdd03);
							String SetEntryDate		= ""+tableModel_ms.getValueAt(i, ColEntryDate);
							String SetUpdateDate	= ""+tableModel_ms.getValueAt(i, ColUpdateDate);
							String SetEntryUser		= ""+tableModel_ms.getValueAt(i, ColEntryUser);
							String SetUpdateUser	= ""+tableModel_ms.getValueAt(i, ColUpdateUser);
							if(GetDECD.equals(SetDeliCd)) {
								UnhitFg	= false;
								tableModel_ms.setValueAt(true, i, 0);
								TB_DeliCd.setText(SetDeliCd);
								TB_DeliName.setText(SetDeliName);
								TB_DeliAdd01.setText(SetDeliAdd01);
								TB_DeliAdd02.setText(SetDeliAdd02);
								TB_DeliAdd03.setText(SetDeliAdd03);
								
								TB_EntryDate.setText(SetEntryDate);
								TB_UpdateDate.setText(SetUpdateDate);
								TB_EntryUser.setText(SetEntryUser);
								TB_UpdateUser.setText(SetUpdateUser);
								TB_CourseOrder.setText(SetCourseOrder);
							}
						}
						if(UnhitFg&&!"JIS".equals(GetDepartmentCd)) {
							Object[] SetOb	= new Object[11];
							
							SetOb[ColFg]			= true;
							SetOb[ColDeliCd]		= GetDECD;
							SetOb[ColCourseOrder]	= "0";
							SetOb[ColDeliName]		= GetDEName01;
							SetOb[ColDeliAdd01]	= GetAdd01;
							SetOb[ColDeliAdd02]	= GetAdd02;
							SetOb[ColDeliAdd03]	= GetAdd03;
							SetOb[ColEntryDate]	= "";
							SetOb[ColUpdateDate]	= "";
							SetOb[ColEntryUser]	= "";
							SetOb[ColUpdateUser]	= "";
							
							tableModel_ms.addRow(SetOb);
							B100_TableControl.AddSortON(tb,tableModel_ms);
							EntryCheck	= true;
							
							TB_DeliCd.setText(GetDECD);
							TB_DeliName.setText(GetDEName01);
							TB_DeliAdd01.setText(GetAdd01);
							TB_DeliAdd02.setText(GetAdd02);
							TB_DeliAdd03.setText(GetAdd03);
							
							TB_EntryDate.setText("");
							TB_UpdateDate.setText("");
							TB_EntryUser.setText("");
							TB_UpdateUser.setText("");
							TB_CourseOrder.setText("0");
						}
					}
					RenewFg = true;
				}
			}
		});
		
		//行削除ボタン押下時の挙動
		DeleteBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					
					TB_DeliCd.setText("");
					TB_DeliName.setText("");
					TB_DeliAdd01.setText("");
					TB_DeliAdd02.setText("");
					TB_DeliAdd03.setText("");
					
					TB_EntryDate.setText("");
					TB_UpdateDate.setText("");
					TB_EntryUser.setText("");
					TB_UpdateUser.setText("");
					TB_CourseOrder.setText("");
					
					int row_count = tableModel_ms.getRowCount();
					Boolean setBL=Boolean.valueOf(false);
					for(int i=0;i<row_count;i++){
						if((boolean)tableModel_ms.getValueAt(i, 0)) {
							tableModel_ms.removeRow(i);
							i=row_count+1;
							EntryCheck	= true;
						}
					}
					row_count = tableModel_ms.getRowCount();
					if(0==row_count) {
						B100_TableControl.AddSortOFF(tb,tableModel_ms);
					}
					RenewFg = true;
				}
			}
		});
		//全削除ボタン押下時の挙動
		AllDeleteBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					
					TB_DeliCd.setText("");
					TB_DeliName.setText("");
					TB_DeliAdd01.setText("");
					TB_DeliAdd02.setText("");
					TB_DeliAdd03.setText("");
					
					TB_EntryDate.setText("");
					TB_UpdateDate.setText("");
					TB_EntryUser.setText("");
					TB_UpdateUser.setText("");
					TB_CourseOrder.setText("");
					
					int row_count = tableModel_ms.getRowCount();
					Boolean setBL=Boolean.valueOf(false);
					for(int i=0;i<row_count;i++){
						tableModel_ms.removeRow(0);
						EntryCheck	= true;
					}
					row_count = tableModel_ms.getRowCount();
					if(0==row_count) {
						B100_TableControl.AddSortOFF(tb,tableModel_ms);
					}
					RenewFg = true;
				}
			}
		});
		
		//チェックボックス操作時の挙動
		tableModel_ms.addTableModelListener(new TableModelListener(){
			public void tableChanged(TableModelEvent e){
				if(RenewFg) {
					RenewFg = false;
					
					TB_DeliCd.setText("");
					TB_DeliName.setText("");
					TB_DeliAdd01.setText("");
					TB_DeliAdd02.setText("");
					TB_DeliAdd03.setText("");
					
					TB_EntryDate.setText("");
					TB_UpdateDate.setText("");
					TB_EntryUser.setText("");
					TB_UpdateUser.setText("");
					TB_CourseOrder.setText("");
					
					int row_count = tableModel_ms.getRowCount();
					Boolean setBL=Boolean.valueOf(false);
					for(int i=0;i<row_count;i++){
						if(i!=e.getFirstRow()){
							tableModel_ms.setValueAt(setBL, i, 0);
						}else {
							if((boolean)tableModel_ms.getValueAt(i, 0)) {
								String GetDeliCd		= ""+tableModel_ms.getValueAt(i, ColDeliCd);
								String GetCourseOrder	= ""+tableModel_ms.getValueAt(i, ColCourseOrder);
								String GetDeliName		= ""+tableModel_ms.getValueAt(i, ColDeliName);
								String GetDeliAdd01		= ""+tableModel_ms.getValueAt(i, ColDeliAdd01);
								String GetDeliAdd02		= ""+tableModel_ms.getValueAt(i, ColDeliAdd02);
								String GetDeliAdd03		= ""+tableModel_ms.getValueAt(i, ColDeliAdd03);
								String GetEntryDate		= ""+tableModel_ms.getValueAt(i, ColEntryDate);
								String GetUpdateDate	= ""+tableModel_ms.getValueAt(i, ColUpdateDate);
								String GetEntryUser		= ""+tableModel_ms.getValueAt(i, ColEntryUser);
								String GetUpdateUser	= ""+tableModel_ms.getValueAt(i, ColUpdateUser);
								
								TB_DeliCd.setText(GetDeliCd);
								TB_DeliName.setText(GetDeliName);
								TB_DeliAdd01.setText(GetDeliAdd01);
								TB_DeliAdd02.setText(GetDeliAdd02);
								TB_DeliAdd03.setText(GetDeliAdd03);
								
								TB_EntryDate.setText(GetEntryDate);
								TB_UpdateDate.setText(GetUpdateDate);
								TB_EntryUser.setText(GetEntryUser);
								TB_UpdateUser.setText(GetUpdateUser);
								TB_CourseOrder.setText(GetCourseOrder);
							}
						}
					}
					RenewFg = true;
				}
			}
		});
		
		NewEntryKickBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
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
						((JFrame)CourseMstSearchSubFm[WT200_CourseMstSearchSubFm.RtJFrame]).setVisible(false);
						((JFrame)CourseMstSearchSubFm[WT200_CourseMstSearchSubFm.RtJFrame]).dispose();
						
						((JFrame)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtJFrame]).setVisible(false);
						((JFrame)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtJFrame]).dispose();
						
						SetX=main_fm.getX();
						SetY=main_fm.getY();
	
						main_fm.setVisible(false);
						main_fm.dispose();
						
						CourseDeliveryMstRenewAndCreate(0,0,"","","","");
					}
					RenewFg = true;
				}
			}
		});
		
		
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
					((JFrame)CourseMstSearchSubFm[WT200_CourseMstSearchSubFm.RtJFrame]).setVisible(false);
					((JFrame)CourseMstSearchSubFm[WT200_CourseMstSearchSubFm.RtJFrame]).dispose();
					
					((JFrame)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtJFrame]).setVisible(false);
					((JFrame)DeliveryMstSearchSubFm[WT200_DeliveryMstSearchSubFm.RtJFrame]).dispose();
					
					SetX=main_fm.getX();
					SetY=main_fm.getY();
	
					main_fm.setVisible(false);
					main_fm.dispose();
					WM100_CourseDeliveryMst_00_Search.CourseDeliveryMstSearch(0, 0);
				}
			}
		});
	}
	private static Object[][] CourseMSTRt(String WhCd,String CourseGpCd,String CourseCd){
		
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
		
		if(!"".equals(WhCd)			){SearchWhCd.add(WhCd);}
		if(!"".equals(CourseGpCd)	){SearchCourseGpCd.add(CourseGpCd);}
		if(!"".equals(CourseCd)		){SearchCourseCd.add(CourseCd);}
		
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
	
	private static Object[][] CourseDeliveryMSTRt(
			String WhCd,String CourseGpCd,String CourseCd,String DeliCd){
		ArrayList<String> SearchWhCd				= new ArrayList<String>();
		ArrayList<String> SearchWHName				= new ArrayList<String>();
		ArrayList<String> SearchCourseGpCd			= new ArrayList<String>();
		ArrayList<String> SearchCourseGpName		= new ArrayList<String>();
		ArrayList<String> SearchCourseCd			= new ArrayList<String>();
		ArrayList<String> SearchCourseName			= new ArrayList<String>();
		ArrayList<String> SearchDeliCd				= new ArrayList<String>();
		ArrayList<String> SearchDeliName			= new ArrayList<String>();
		ArrayList<Integer> SearchCourseOrderMin		= new ArrayList<Integer>();
		ArrayList<Integer> SearchCourseOrderMax		= new ArrayList<Integer>();
		ArrayList<String> SearchDriverWhCd			= new ArrayList<String>();
		ArrayList<String> SearchDriverWhName		= new ArrayList<String>();
		ArrayList<String> SearchDriverCompanyCd		= new ArrayList<String>();
		ArrayList<String> SearchDriverCompanyName	= new ArrayList<String>();
		ArrayList<String> SearchDriverCd			= new ArrayList<String>();
		ArrayList<String> SearchDriverName			= new ArrayList<String>();
		ArrayList<Integer> SearchSetBinNo			= new ArrayList<Integer>();
		ArrayList<String> SearchEntryDateStr		= new ArrayList<String>();
		ArrayList<String> SearchEntryDateEnd		= new ArrayList<String>();
		ArrayList<String> SearchUpdateDateStr		= new ArrayList<String>();
		ArrayList<String> SearchUpdateDateEnd		= new ArrayList<String>();
		boolean AllSearch	 = false;
		
		WhCd		= B100_TextControl.Trim(WhCd);
		CourseGpCd	= B100_TextControl.Trim(CourseGpCd);
		CourseCd	= B100_TextControl.Trim(CourseCd);
		DeliCd		= B100_TextControl.Trim(DeliCd);
		
		if(!"".equals(WhCd)			){SearchWhCd.add(WhCd);}
		if(!"".equals(CourseGpCd)	){SearchCourseGpCd.add(CourseGpCd);}
		if(!"".equals(CourseCd)		){SearchCourseCd.add(CourseCd);}
		if(!"".equals(DeliCd)		){SearchDeliCd.add(DeliCd);}
		
		Object[][] CourseDeliveryMSTRt	= M100_CourseDeliveryMSTRt.CourseDeliveryMSTRt(
									SearchWhCd
									,SearchWHName
									,SearchCourseGpCd
									,SearchCourseGpName
									,SearchCourseCd
									,SearchCourseName
									,SearchDeliCd
									,SearchDeliName
									,SearchCourseOrderMin
									,SearchCourseOrderMax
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
									,AllSearch
									);
		
		return CourseDeliveryMSTRt;
	}
}