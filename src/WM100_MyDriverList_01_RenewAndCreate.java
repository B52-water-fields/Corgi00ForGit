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

public class WM100_MyDriverList_01_RenewAndCreate{
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	static boolean EntryCheck;
	
	static final int ColFg								= 0;
	static final int ColMyDriverCd					= 1;
	static final int ColDriverCallName				= 2;
	static final int ColSetBinNo						= 3;
	static final int ColDriverUserCd					= 4;
	static final int ColDriverUserName				= 5;
	static final int ColDriverWHCD					= 6;
	static final int ColDriverWHName					= 7;
	static final int ColDriverShippingCompanyCd		= 8;
	static final int ColDriverShippingCompanyName	= 9;
	static final int ColEntryDate						=10;
	static final int ColUpdateDate					=11;
	static final int ColEntryUser						=12;
	static final int ColUpdateUser					=13;
	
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
		
		Object[] MyDriverMstSubFm	= WT200_MyDriverMstSubFm.MyDriverMstSubFm(x+10,y+10,"");
		Object[] DriverSearchSubFm	= WT200_DriverSearchSubFm.DriverSearchSubFm(x+10,y+10,"");
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,1160,780,"Corgi00俺の構成員登録・更新　WM100_MyDriverList_01_RenewAndCreate","");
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
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00俺の構成員登録・更新.png");
			}
		});
		main_fm.add(entry_btn);
		
		Object[][] RtMyDriverListRt	= M100_MyDriverListRt.RtMyDriverListRt();
		
		JLabel LB_MyDriverListCd			= B100_FrameParts.JLabelSet(  0, 50,150,20,(String)RtMyDriverListRt[M100_MyDriverListRt.ColMyDriverListCd][3]				+":"	,11,1);
		JLabel LB_MyDriverListName			= B100_FrameParts.JLabelSet(  0, 75,150,20,(String)RtMyDriverListRt[M100_MyDriverListRt.ColMyDriverListName][3]				+":"	,11,1);
		JLabel LB_UseWHCD					= B100_FrameParts.JLabelSet(  0,100,150,20,(String)RtMyDriverListRt[M100_MyDriverListRt.ColUseWHCD][3]						+":"	,11,1);
		JLabel LB_UseShippingCompanyCd		= B100_FrameParts.JLabelSet(  0,125,150,20,(String)RtMyDriverListRt[M100_MyDriverListRt.ColUseShippingCompanyCd][3]		+":"	,11,1);
		JLabel LB_UseUserCd					= B100_FrameParts.JLabelSet(  0,150,150,20,(String)RtMyDriverListRt[M100_MyDriverListRt.ColUseUserCd][3]						+":"	,11,1);
		JLabel LB_UseUserName				= B100_FrameParts.JLabelSet(  0,175,150,20,(String)RtMyDriverListRt[M100_MyDriverListRt.ColUseUserName][3]					+":"	,11,1);
		
		JLabel LB_MyDriverCd				= B100_FrameParts.JLabelSet(  0,225,150,20,(String)RtMyDriverListRt[M100_MyDriverListRt.ColMyDriverCd][3]					+":"	,11,1);
		JLabel LB_DriverCallName			= B100_FrameParts.JLabelSet(  0,250,150,20,(String)RtMyDriverListRt[M100_MyDriverListRt.ColDriverCallName][3]				+":"	,11,1);
		JLabel LB_SetBinNo					= B100_FrameParts.JLabelSet(  0,275,150,20,(String)RtMyDriverListRt[M100_MyDriverListRt.ColSetBinNo][3]						+":"	,11,1);
		JLabel LB_DriverWHCD				= B100_FrameParts.JLabelSet(  0,300,150,20,(String)RtMyDriverListRt[M100_MyDriverListRt.ColDriverWHCD][3]					+":"	,11,1);
		JLabel LB_DriverShippingCompanyCd	= B100_FrameParts.JLabelSet(  0,325,150,20,(String)RtMyDriverListRt[M100_MyDriverListRt.ColDriverShippingCompanyCd][3]		+":"	,11,1);
		JLabel LB_DriverUserCd				= B100_FrameParts.JLabelSet(  0,350,150,20,(String)RtMyDriverListRt[M100_MyDriverListRt.ColDriverUserCd][3]					+":"	,11,1);
		JLabel LB_DriverUserName			= B100_FrameParts.JLabelSet(  0,375,150,20,(String)RtMyDriverListRt[M100_MyDriverListRt.ColDriverUserName][3]				+":"	,11,1);
		JLabel LB_EntryDate					= B100_FrameParts.JLabelSet(  0,400,150,20,(String)RtMyDriverListRt[M100_MyDriverListRt.ColEntryDate][3]						+":"	,11,1);
		JLabel LB_UpdateDate				= B100_FrameParts.JLabelSet(  0,425,150,20,(String)RtMyDriverListRt[M100_MyDriverListRt.ColUpdateDate][3]					+":"	,11,1);
		JLabel LB_EntryUser					= B100_FrameParts.JLabelSet(  0,450,150,20,(String)RtMyDriverListRt[M100_MyDriverListRt.ColEntryUser][3]						+":"	,11,1);
		JLabel LB_UpdateUser				= B100_FrameParts.JLabelSet(  0,475,150,20,(String)RtMyDriverListRt[M100_MyDriverListRt.ColUpdateUser][3]					+":"	,11,1);
		
		final JTextField  TB_MyDriverListCd				= B100_FrameParts.JTextFieldSet(				150, 50,100,20,MyDriverListCd,11,0);
		final JTextField  TB_MyDriverListName			= B100_FrameParts.JTextFieldSet(				150, 75,250,20,"",11,0);
		final JComboBox   TB_UseWHCD					= B100_FrameParts.JComboBoxSet( 				150,100,200,20,B100_DefaultVariable.WhList[0],11);
		final JComboBox   TB_UseShippingCompanyCd		= B100_FrameParts.JComboBoxSet( 				150,125,200,20,B100_DefaultVariable.ShippingCompanyList[0],11);
		final JTextField  TB_UseUserCd					= B100_FrameParts.JTextFieldSet(				150,150,100,20,"",11,0);
		final JTextField  TB_UseUserName				= B100_FrameParts.JTextFieldSet(				150,175,250,20,"",11,0);
		
		final JTextField  TB_MyDriverCd					= B100_FrameParts.JTextFieldSet(				150,225,100,20,MyDriverCd,11,0);
		final JTextField  TB_DriverCallName				= B100_FrameParts.JTextFieldSet(				150,250,250,20,"",11,0);
		final JFormattedTextField TB_SetBinNo			= B100_FrameParts.JFormattedTextFieldSet(	150,275, 70,20,"",10,1,"####");
		final JComboBox   TB_DriverWHCD					= B100_FrameParts.JComboBoxSet( 				150,300,200,20,B100_DefaultVariable.WhList[0],11);
		final JComboBox   TB_DriverShippingCompanyCd	= B100_FrameParts.JComboBoxSet( 				150,325,200,20,B100_DefaultVariable.ShippingCompanyList[0],11);
		final JTextField  TB_DriverUserCd				= B100_FrameParts.JTextFieldSet(				150,350,100,20,"",11,0);
		final JTextField  TB_DriverUserName				= B100_FrameParts.JTextFieldSet(				150,375,250,20,"",11,0);
		final JFormattedTextField TB_EntryDate			= B100_FrameParts.JFormattedTextFieldSet(	150,400,110,20,"",10,0,"YYYY/MM/DD HH:MM:SS");
		final JFormattedTextField TB_UpdateDate			= B100_FrameParts.JFormattedTextFieldSet(	150,425,110,20,"",10,0,"YYYY/MM/DD HH:MM:SS");
		final JTextField  TB_EntryUser					= B100_FrameParts.JTextFieldSet(				150,450,250,20,"",11,0);
		final JTextField  TB_UpdateUser					= B100_FrameParts.JTextFieldSet(				150,475,250,20,"",11,0);
		
		TB_UseWHCD.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.WhList[1],A00000_Main.LoginUserWH,true));
		TB_UseShippingCompanyCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.ShippingCompanyList[1],A00000_Main.LoginUserCompany,true));
		TB_DriverWHCD.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.WhList[1],A00000_Main.LoginUserWH,true));
		TB_DriverShippingCompanyCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.ShippingCompanyList[1],A00000_Main.LoginUserCompany,true));
		
		TB_MyDriverCd.setBackground(B100_FrameParts.SelectColer("Entry"));
		TB_DriverCallName.setBackground(B100_FrameParts.SelectColer("Entry"));
		TB_SetBinNo.setBackground(B100_FrameParts.SelectColer("Entry"));
		
		TB_MyDriverListCd.setEnabled(false);
		TB_MyDriverListName.setEnabled(false);
		TB_UseWHCD.setEnabled(false);
		TB_UseShippingCompanyCd.setEnabled(false);
		TB_UseUserCd.setEnabled(false);
		TB_UseUserName.setEnabled(false);
		
		TB_DriverWHCD.setEnabled(false);
		TB_DriverShippingCompanyCd.setEnabled(false);
		TB_DriverUserCd.setEnabled(false);
		TB_DriverUserName.setEnabled(false);
		TB_EntryDate.setEnabled(false);
		TB_UpdateDate.setEnabled(false);
		TB_EntryUser.setEnabled(false);
		TB_UpdateUser.setEnabled(false);
		
		//モード切替ボタン
		JButton ModeChangeBtn 			= B100_FrameParts.BtnSet(	260, 50,100,20,"新規登録モード",9);
		JButton MyDriverMstSearchBtn 	= B100_FrameParts.BtnSet(	260, 50,100,20,"俺の組検索",9);
		JButton DriverSearchBtn 		= B100_FrameParts.BtnSet(	260,350,100,20,"乗務員検索",9);
		JButton RenewSetBtn				= B100_FrameParts.BtnSet(	270,225,100,20,"行修正反映",11);
		main_fm.add(RenewSetBtn);
		
		String[] columnNames = {
				 "Fg"
				,(String)RtMyDriverListRt[M100_MyDriverListRt.ColMyDriverCd][3]
				,(String)RtMyDriverListRt[M100_MyDriverListRt.ColDriverCallName][3]
				,(String)RtMyDriverListRt[M100_MyDriverListRt.ColSetBinNo][3]
				,(String)RtMyDriverListRt[M100_MyDriverListRt.ColDriverUserCd][3]
				,(String)RtMyDriverListRt[M100_MyDriverListRt.ColDriverUserName][3]
				,(String)RtMyDriverListRt[M100_MyDriverListRt.ColDriverWHCD][3]
				,(String)RtMyDriverListRt[M100_MyDriverListRt.ColDriverWHName][3]
				,(String)RtMyDriverListRt[M100_MyDriverListRt.ColDriverShippingCompanyCd][3]
				,(String)RtMyDriverListRt[M100_MyDriverListRt.ColDriverShippingCompanyName][3]
				,(String)RtMyDriverListRt[M100_MyDriverListRt.ColEntryDate][3]
				,(String)RtMyDriverListRt[M100_MyDriverListRt.ColUpdateDate][3]
				,(String)RtMyDriverListRt[M100_MyDriverListRt.ColEntryUser][3]
				,(String)RtMyDriverListRt[M100_MyDriverListRt.ColUpdateUser][3]
				};	//表示列順の修正でここも直す必要あるのでもう少し考えたい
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
		
		column = columnModel.getColumn(ColFg);								column.setPreferredWidth( 30*A00000_Main.Mul/A00000_Main.Div);
		column = columnModel.getColumn(ColMyDriverCd);					column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
		column = columnModel.getColumn(ColDriverCallName);				column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
		column = columnModel.getColumn(ColSetBinNo);						column.setPreferredWidth( 60*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRenderer());
		column = columnModel.getColumn(ColDriverWHCD);					column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
		column = columnModel.getColumn(ColDriverWHName);					column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
		column = columnModel.getColumn(ColDriverShippingCompanyCd);		column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
		column = columnModel.getColumn(ColDriverShippingCompanyName);	column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
		column = columnModel.getColumn(ColDriverUserCd);					column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
		column = columnModel.getColumn(ColDriverUserName);				column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
		column = columnModel.getColumn(ColEntryDate);						column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
		column = columnModel.getColumn(ColUpdateDate);					column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
		column = columnModel.getColumn(ColEntryUser);						column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
		column = columnModel.getColumn(ColUpdateUser);					column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
		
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
		
		boolean NewEntry = true;
		if(!"".equals(MyDriverListCd)) {
			Object[][] MyDriverMstRt	= MyDriverMstRt(MyDriverListCd);
			if(1==MyDriverMstRt.length) {
				NewEntry	= false;
				String GetMyDriverListCd			= (String)MyDriverMstRt[0][M100_MyDriverMstRt.ColMyDriverListCd];				//乗務員リストコード
				String GetMyDriverListName			= (String)MyDriverMstRt[0][M100_MyDriverMstRt.ColMyDriverListName];			//乗務員リスト名
				String GetUseWHCD					= (String)MyDriverMstRt[0][M100_MyDriverMstRt.ColUseWHCD];						//利用者所属倉庫コード
				String GetUseWHName					= (String)MyDriverMstRt[0][M100_MyDriverMstRt.ColUseWHName];					//利用者所属倉庫名
				String GetUseShippingCompanyCd		= (String)MyDriverMstRt[0][M100_MyDriverMstRt.ColUseShippingCompanyCd];		//利用者所属運送会社CD
				String GetUseShippingCompanyName	= (String)MyDriverMstRt[0][M100_MyDriverMstRt.ColUseShippingCompanyName];	//利用者所属運送会社名
				String GetUseUserCd					= (String)MyDriverMstRt[0][M100_MyDriverMstRt.ColUseUserCd];					//利用者CD
				String GetUseUserName				= (String)MyDriverMstRt[0][M100_MyDriverMstRt.ColUseUserName];				//利用者名
				
				TB_MyDriverListCd.setText(GetMyDriverListCd);
				TB_MyDriverListName.setText(GetMyDriverListName);
				TB_UseWHCD.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.WhList[1],GetUseWHCD,true));
				TB_UseShippingCompanyCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.ShippingCompanyList[1],GetUseShippingCompanyCd,true));
				TB_UseUserCd.setText(GetUseUserCd);
				TB_UseUserName.setText(GetUseUserName);
				
				Object[][] MyDriverListRt	= MyDriverListRt(MyDriverListCd);
				for(int i=0;i<MyDriverListRt.length;i++) {
					String GetMyDriverCd				= (String)MyDriverListRt[i][M100_MyDriverListRt.ColMyDriverCd];
					String GetDriverCallName			= (String)MyDriverListRt[i][M100_MyDriverListRt.ColDriverCallName];
					int GetSetBinNo						= (int)MyDriverListRt[i][M100_MyDriverListRt.ColSetBinNo];
					String GetDriverWHCD				= (String)MyDriverListRt[i][M100_MyDriverListRt.ColDriverWHCD];
					String GetDriverWHName				= (String)MyDriverListRt[i][M100_MyDriverListRt.ColDriverWHName];
					String GetDriverShippingCompanyCd	= (String)MyDriverListRt[i][M100_MyDriverListRt.ColDriverShippingCompanyCd];
					String GetDriverShippingCompanyName	= (String)MyDriverListRt[i][M100_MyDriverListRt.ColDriverShippingCompanyName];
					String GetDriverUserCd				= (String)MyDriverListRt[i][M100_MyDriverListRt.ColDriverUserCd];
					String GetDriverUserName			= (String)MyDriverListRt[i][M100_MyDriverListRt.ColDriverUserName];
					String GetEntryDate					= (String)MyDriverListRt[i][M100_MyDriverListRt.ColEntryDate];
					String GetUpdateDate				= (String)MyDriverListRt[i][M100_MyDriverListRt.ColUpdateDate];
					String GetEntryUser					= (String)MyDriverListRt[i][M100_MyDriverListRt.ColEntryUser];
					String GetUpdateUser				= (String)MyDriverListRt[i][M100_MyDriverListRt.ColUpdateUser];
					
					Object[] SetOb = new Object[14];
					SetOb[ColFg]	= false;
					SetOb[ColMyDriverCd]					= GetMyDriverCd;
					SetOb[ColDriverCallName]				= GetDriverCallName;
					SetOb[ColSetBinNo]						= GetSetBinNo;
					SetOb[ColDriverWHCD]					= GetDriverWHCD;
					SetOb[ColDriverWHName]				= GetDriverWHName;
					SetOb[ColDriverShippingCompanyCd]	= GetDriverShippingCompanyCd;
					SetOb[ColDriverShippingCompanyName]	= GetDriverShippingCompanyName;
					SetOb[ColDriverUserCd]				= GetDriverUserCd;
					SetOb[ColDriverUserName]				= GetDriverUserName;
					SetOb[ColEntryDate]					= GetEntryDate;
					SetOb[ColUpdateDate]					= GetUpdateDate;
					SetOb[ColEntryUser]					= GetEntryUser;
					SetOb[ColUpdateUser]					= GetUpdateUser;
					
					if(MyDriverCd.equals(GetMyDriverCd)) {
						SetOb[ColFg]	= true;
						
						TB_MyDriverCd.setText(GetMyDriverCd);
						TB_DriverCallName.setText(GetDriverCallName);
						TB_SetBinNo.setText(""+GetSetBinNo);
						TB_DriverWHCD.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.WhList[1],GetDriverWHCD,true));
						TB_DriverShippingCompanyCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.ShippingCompanyList[1],GetDriverShippingCompanyCd,true));
						TB_DriverUserCd.setText(GetDriverUserCd);
						TB_DriverUserName.setText(GetDriverUserName);
						TB_EntryDate.setText(GetEntryDate);
						TB_UpdateDate.setText(GetUpdateDate);
						TB_EntryUser.setText(GetEntryUser);
						TB_UpdateUser.setText(GetUpdateUser);
					}
					
					tableModel_ms.addRow(SetOb);
					
				}
			}
		}
		if(NewEntry) {
			main_fm.add(MyDriverMstSearchBtn);
		}else {
			main_fm.add(ModeChangeBtn);
			main_fm.add(DriverSearchBtn);
			main_fm.add(RenewSetBtn);
		}
		
		main_fm.add(LB_MyDriverListCd);
		main_fm.add(LB_MyDriverListName);
		main_fm.add(LB_UseWHCD);
		main_fm.add(LB_UseShippingCompanyCd);
		main_fm.add(LB_UseUserCd);
		main_fm.add(LB_UseUserName);
		
		main_fm.add(LB_MyDriverCd);
		main_fm.add(LB_DriverWHCD);
		main_fm.add(LB_DriverShippingCompanyCd);
		main_fm.add(LB_DriverUserCd);
		main_fm.add(LB_DriverUserName);
		main_fm.add(LB_DriverCallName);
		main_fm.add(LB_SetBinNo);
		
		main_fm.add(LB_EntryDate);
		main_fm.add(LB_UpdateDate);
		main_fm.add(LB_EntryUser);
		main_fm.add(LB_UpdateUser);
		
		main_fm.add(TB_MyDriverListCd);
		main_fm.add(TB_MyDriverListName);
		main_fm.add(TB_UseWHCD);
		main_fm.add(TB_UseShippingCompanyCd);
		main_fm.add(TB_UseUserCd);
		main_fm.add(TB_UseUserName);
		
		main_fm.add(TB_MyDriverCd);
		main_fm.add(TB_DriverWHCD);
		main_fm.add(TB_DriverShippingCompanyCd);
		main_fm.add(TB_DriverUserCd);
		main_fm.add(TB_DriverUserName);
		main_fm.add(TB_DriverCallName);
		main_fm.add(TB_SetBinNo);
		
		main_fm.add(TB_EntryDate);
		main_fm.add(TB_UpdateDate);
		main_fm.add(TB_EntryUser);
		main_fm.add(TB_UpdateUser);
		
		main_fm.setVisible(true);
		RenewFg=true;
		
		//登録ボタン押下時の挙動
		entry_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					
					String GetMyDriverListCd	= B100_TextControl.Trim(TB_MyDriverListCd.getText());
					Object[][] MyDriverMstRt	= MyDriverMstRt(GetMyDriverListCd);
					
					if(1==MyDriverMstRt.length) {
						//一旦対象の俺の構成員をデータベースから削除
						String tgt_table		= "KM0126_MyDriverList";
						String[] judg_field		= new String[1];
						String[][] judg_data	= new String[1][1];
						String TgtDB			= "NYANKO";
						
						judg_field[0]	= "MyDriverListCd";
						
						judg_data[0][0]	= GetMyDriverListCd;
						A100_DeleteSQL.DeleteSql(tgt_table,judg_field,judg_data,TgtDB);
						
						String now_dtm = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1];
						int RowCount = tableModel_ms.getRowCount();
						tgt_table = "KM0126_MyDriverList";
						TgtDB = "NYANKO";
						int non_msg_fg = 1;
						
						String[] SetMyDriverListCd			= new String[RowCount];
						String[] SetMyDriverCd				= new String[RowCount];
						String[] SetDriverWHCD				= new String[RowCount];
						String[] SetDriverShippingCompanyCd	= new String[RowCount];
						String[] SetDriverUserCd			= new String[RowCount];
						String[] SetDriverCallName			= new String[RowCount];
						String[] SetSetBinNo				= new String[RowCount];
						String[] SetEntryDate				= new String[RowCount];
						String[] SetUpdateDate				= new String[RowCount];
						String[] SetEntryUser				= new String[RowCount];
						String[] SetUpdateUser				= new String[RowCount];
						
						for(int i=0;i<RowCount;i++) {
							SetMyDriverListCd[i]			= GetMyDriverListCd;
							SetMyDriverCd[i]				= B100_TextControl.Trim(""+tableModel_ms.getValueAt(i, ColMyDriverCd));
							SetDriverWHCD[i]				= B100_TextControl.Trim(""+tableModel_ms.getValueAt(i, ColDriverWHCD));
							SetDriverShippingCompanyCd[i]	= B100_TextControl.Trim(""+tableModel_ms.getValueAt(i, ColDriverShippingCompanyCd));
							SetDriverUserCd[i]				= B100_TextControl.Trim(""+tableModel_ms.getValueAt(i, ColDriverUserCd));
							SetDriverCallName[i]			= B100_TextControl.Trim(""+tableModel_ms.getValueAt(i, ColDriverCallName));
							SetSetBinNo[i]					= ""+B100_TextControl.TextToInt(""+tableModel_ms.getValueAt(i, ColSetBinNo));
							SetEntryDate[i]					= now_dtm;
							SetUpdateDate[i]				= now_dtm;
							SetEntryUser[i]					= "(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName;
							SetUpdateUser[i]				= "(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName;
						}
						Object[][] SetString = {
								 {"MyDriverListCd"				,"1"	,"1"	,"Key"	,SetMyDriverListCd}				//乗務員リストコード
								,{"MyDriverCd"					,"1"	,"1"	,"Key"	,SetMyDriverCd}					//乗務員呼出しコード
								,{"DriverWHCD"					,"1"	,"1"	,""		,SetDriverWHCD}					//乗務員所属倉庫コード
								,{"DriverShippingCompanyCd"		,"1"	,"1"	,""		,SetDriverShippingCompanyCd}	//乗務員所属運送会社CD
								,{"DriverUserCd"				,"1"	,"1"	,""		,SetDriverUserCd}				//乗務員ユーザーCD
								,{"DriverCallName"				,"1"	,"1"	,""		,SetDriverCallName}				//乗務員ユーザー呼称
								,{"SetBinNo"					,"1"	,"1"	,""		,SetSetBinNo}					//二次配車時にセットする便NO
								,{"EntryDate"					,"1"	,"0"	,""		,SetEntryDate}					//登録日
								,{"UpdateDate"					,"1"	,"1"	,""		,SetUpdateDate}					//更新日
								,{"EntryUser"					,"1"	,"0"	,""		,SetEntryUser}					//登録者
								,{"UpdateUser"					,"1"	,"1"	,""		,SetUpdateUser}					//更新者
								};
						A100_InsertUpdateSQL.InsertUpdateSomeRecord(SetString,tgt_table,TgtDB,non_msg_fg);
						
						((JFrame)MyDriverMstSubFm[WT200_MyDriverMstSubFm.RtJFrame]).setVisible(false);
						((JFrame)DriverSearchSubFm[WT200_DriverSearchSubFm.RtJFrame]).setVisible(false);
						
						((JFrame)MyDriverMstSubFm[WT200_MyDriverMstSubFm.RtJFrame]).dispose();
						((JFrame)DriverSearchSubFm[WT200_DriverSearchSubFm.RtJFrame]).dispose();
						
						SetX=main_fm.getX();
						SetY=main_fm.getY();
		
						main_fm.setVisible(false);
						main_fm.dispose();
						MyDriverListRenewAndCreate(0,0,GetMyDriverListCd,"");
					}
					
					
					RenewFg = true;
				}
			}
		});
		
		//行修正反映ボタン押下時の挙動
		RenewSetBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					
					String SetMyDriverCd					= B100_TextControl.Trim(TB_MyDriverCd.getText());
					String SetDriverCallName				= B100_TextControl.Trim(TB_DriverCallName.getText());
					String SetSetBinNo						= ""+B100_TextControl.TextToInt(TB_SetBinNo.getText());
					String SetDriverWHCD					= B100_TextControl.Trim(B100_DefaultVariable.WhList[1][TB_DriverWHCD.getSelectedIndex()]);
					String SetDriverWHName					= B100_TextControl.Trim(B100_DefaultVariable.WhList[2][TB_DriverWHCD.getSelectedIndex()]);
					String SetDriverShippingCompanyCd		= B100_TextControl.Trim(B100_DefaultVariable.ShippingCompanyList[1][TB_DriverShippingCompanyCd.getSelectedIndex()]);
					String SetDriverShippingCompanyName		= B100_TextControl.Trim(B100_DefaultVariable.ShippingCompanyList[2][TB_DriverShippingCompanyCd.getSelectedIndex()]);
					String SetDriverUserCd					= B100_TextControl.Trim(TB_DriverUserCd.getText());
					String SetDriverUserName				= B100_TextControl.Trim(TB_DriverUserName.getText());
					String SetEntryDate						= B100_TextControl.Trim(TB_EntryDate.getText());
					String SetUpdateDate					= B100_TextControl.Trim(TB_UpdateDate.getText());
					String SetEntryUser						= B100_TextControl.Trim(TB_EntryUser.getText());
					String SetUpdateUser					= B100_TextControl.Trim(TB_UpdateUser.getText());
					
					
					
					if("".equals(SetMyDriverCd)||"".equals(SetDriverCallName)) {
						JOptionPane.showMessageDialog(null, "呼び出しコードとニックネームは必須じゃよ");
					}else {
						EntryCheck	= true;
						boolean AddFg = true;
						int row_count = tableModel_ms.getRowCount();
						for(int i=0;i<row_count;i++){
							tableModel_ms.setValueAt(false, i, 0);
							String CheckMyDriverCd	= ""+tableModel_ms.getValueAt(i, ColMyDriverCd);
							
							if(CheckMyDriverCd.equals(SetMyDriverCd)) {
								tableModel_ms.setValueAt(true, 							i, ColFg);
								tableModel_ms.setValueAt(SetMyDriverCd, 				i, ColMyDriverCd);
								tableModel_ms.setValueAt(SetDriverCallName, 			i, ColDriverCallName);
								tableModel_ms.setValueAt(SetSetBinNo, 					i, ColSetBinNo);
								tableModel_ms.setValueAt(SetDriverUserCd, 				i, ColDriverUserCd);
								tableModel_ms.setValueAt(SetDriverUserName, 			i, ColDriverUserName);
								tableModel_ms.setValueAt(SetDriverWHCD, 				i, ColDriverWHCD);
								tableModel_ms.setValueAt(SetDriverWHName,				i, ColDriverWHName);
								tableModel_ms.setValueAt(SetDriverShippingCompanyCd, 	i, ColDriverShippingCompanyCd);
								tableModel_ms.setValueAt(SetDriverShippingCompanyName, 	i, ColDriverShippingCompanyName);
								tableModel_ms.setValueAt(SetEntryDate, 					i, ColEntryDate);
								tableModel_ms.setValueAt(SetUpdateDate, 				i, ColUpdateDate);
								tableModel_ms.setValueAt(SetEntryUser, 					i, ColEntryUser);
								tableModel_ms.setValueAt(SetUpdateUser, 				i, ColUpdateUser);
								
								AddFg = false;
							}
						}
						if(AddFg) {
							Object[] SetOb = new Object[14];
							SetOb[ColFg]							= true;
							SetOb[ColMyDriverCd]					= SetMyDriverCd;
							SetOb[ColDriverCallName]				= SetDriverCallName;
							SetOb[ColSetBinNo]						= SetSetBinNo;
							SetOb[ColDriverUserCd]				= SetDriverUserCd;
							SetOb[ColDriverUserName]				= SetDriverUserName;
							SetOb[ColDriverWHCD]					= SetDriverWHCD;
							SetOb[ColDriverWHName]				= SetDriverWHName;
							SetOb[ColDriverShippingCompanyCd]	= SetDriverShippingCompanyCd;
							SetOb[ColDriverShippingCompanyName]	= SetDriverShippingCompanyName;
							SetOb[ColEntryDate]					= SetEntryDate;
							SetOb[ColUpdateDate]					= SetUpdateDate;
							SetOb[ColEntryUser]					= SetEntryUser;
							SetOb[ColUpdateUser]					= SetUpdateUser;
							
							tableModel_ms.addRow(SetOb);
						}
					}
					int row_count = tableModel_ms.getRowCount();
					if(0<row_count) {
						B100_TableControl.AddSortON(tb,tableModel_ms);
					}else {
						B100_TableControl.AddSortOFF(tb,tableModel_ms);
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
					
					TB_MyDriverCd.setText("");
					TB_DriverCallName.setText("");
					TB_SetBinNo.setText("");
					TB_DriverWHCD.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.WhList[1],A00000_Main.LoginUserWH,true));
					TB_DriverShippingCompanyCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.ShippingCompanyList[1],A00000_Main.LoginUserCompany,true));
					TB_DriverUserCd.setText("");
					TB_DriverUserName.setText("");
					TB_EntryDate.setText("");
					TB_UpdateDate.setText("");
					TB_EntryUser.setText("");
					TB_UpdateUser.setText("");
					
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
					
					TB_MyDriverCd.setText("");
					TB_DriverCallName.setText("");
					TB_SetBinNo.setText("");
					TB_DriverWHCD.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.WhList[1],A00000_Main.LoginUserWH,true));
					TB_DriverShippingCompanyCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.ShippingCompanyList[1],A00000_Main.LoginUserCompany,true));
					TB_DriverUserCd.setText("");
					TB_DriverUserName.setText("");
					TB_EntryDate.setText("");
					TB_UpdateDate.setText("");
					TB_EntryUser.setText("");
					TB_UpdateUser.setText("");
					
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
					
					TB_MyDriverCd.setText("");
					TB_DriverCallName.setText("");
					TB_SetBinNo.setText("");
					TB_DriverWHCD.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.WhList[1],A00000_Main.LoginUserWH,true));
					TB_DriverShippingCompanyCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.ShippingCompanyList[1],A00000_Main.LoginUserCompany,true));
					TB_DriverUserCd.setText("");
					TB_DriverUserName.setText("");
					TB_EntryDate.setText("");
					TB_UpdateDate.setText("");
					TB_EntryUser.setText("");
					TB_UpdateUser.setText("");
					
					int row_count = tableModel_ms.getRowCount();
					Boolean setBL=Boolean.valueOf(false);
					for(int i=0;i<row_count;i++){
						if(i!=e.getFirstRow()){
							tableModel_ms.setValueAt(setBL, i, 0);
						}else {
							if((boolean)tableModel_ms.getValueAt(i, 0)) {
								String GetMyDriverCd				= ""+tableModel_ms.getValueAt(i, ColMyDriverCd);
								String GetDriverCallName			= ""+tableModel_ms.getValueAt(i, ColDriverCallName);
								String GetSetBinNo					= ""+tableModel_ms.getValueAt(i, ColSetBinNo);
								String GetDriverWHCD				= ""+tableModel_ms.getValueAt(i, ColDriverWHCD);
								String GetDriverShippingCompanyCd	= ""+tableModel_ms.getValueAt(i, ColDriverShippingCompanyCd);
								String GetDriverUserCd				= ""+tableModel_ms.getValueAt(i, ColDriverUserCd);
								String GetDriverUserName			= ""+tableModel_ms.getValueAt(i, ColDriverUserName);
								String GetEntryDate					= ""+tableModel_ms.getValueAt(i, ColEntryDate);
								String GetUpdateDate				= ""+tableModel_ms.getValueAt(i, ColUpdateDate);
								String GetEntryUser					= ""+tableModel_ms.getValueAt(i, ColEntryUser);
								String GetUpdateUser				= ""+tableModel_ms.getValueAt(i, ColUpdateUser);
								
								TB_MyDriverCd.setText(GetMyDriverCd);
								TB_DriverCallName.setText(GetDriverCallName);
								TB_SetBinNo.setText(GetSetBinNo);
								TB_DriverWHCD.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.WhList[1],GetDriverWHCD,true));
								TB_DriverShippingCompanyCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.ShippingCompanyList[1],GetDriverShippingCompanyCd,true));
								TB_DriverUserCd.setText(GetDriverUserCd);
								TB_DriverUserName.setText(GetDriverUserName);
								TB_EntryDate.setText(GetEntryDate);
								TB_UpdateDate.setText(GetUpdateDate);
								TB_EntryUser.setText(GetEntryUser);
								TB_UpdateUser.setText(GetUpdateUser);
							}
						}
					}
					RenewFg = true;
				}
			}
		});
		//乗務員検索ボタン押下時の挙動
		DriverSearchBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					((JFrame)DriverSearchSubFm[WT200_DriverSearchSubFm.RtJFrame]).setVisible(true);
					RenewFg = true;
				}
			}
		});
		
		//乗務員検索子画面登録ボタン押下時の挙動
		((JButton)DriverSearchSubFm[WT200_DriverSearchSubFm.EntryBtn]).addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					
					boolean KickFg = false;
					int RowCount	= ((DefaultTableModel)DriverSearchSubFm[WT200_DriverSearchSubFm.RtDefaultTableModel]).getRowCount();
					for(int i=0;i<RowCount;i++) {
						if((boolean)((DefaultTableModel)DriverSearchSubFm[WT200_DriverSearchSubFm.RtDefaultTableModel]).getValueAt(i, 0)) {
							String GetWHCD					= ""+((DefaultTableModel)DriverSearchSubFm[WT200_DriverSearchSubFm.RtDefaultTableModel]).getValueAt(i, 1+M100_UserMstRt.ColWHCD);
							String GetWHName				= ""+((DefaultTableModel)DriverSearchSubFm[WT200_DriverSearchSubFm.RtDefaultTableModel]).getValueAt(i, 1+M100_UserMstRt.ColWHName);
							String GetShippingCompanyCd		= ""+((DefaultTableModel)DriverSearchSubFm[WT200_DriverSearchSubFm.RtDefaultTableModel]).getValueAt(i, 1+M100_UserMstRt.ColShippingCompanyCd);
							String GetShippingCompanyName01	= ""+((DefaultTableModel)DriverSearchSubFm[WT200_DriverSearchSubFm.RtDefaultTableModel]).getValueAt(i, 1+M100_UserMstRt.ColShippingCompanyName01);
							String GetUserCd				= ""+((DefaultTableModel)DriverSearchSubFm[WT200_DriverSearchSubFm.RtDefaultTableModel]).getValueAt(i, 1+M100_UserMstRt.ColUserCd);
							int AuthorityFG					= B100_TextControl.TextToInt(""+((DefaultTableModel)DriverSearchSubFm[WT200_DriverSearchSubFm.RtDefaultTableModel]).getValueAt(i, 1+M100_UserMstRt.ColAuthorityFG));
							String GetUserName01			= ""+((DefaultTableModel)DriverSearchSubFm[WT200_DriverSearchSubFm.RtDefaultTableModel]).getValueAt(i, 1+M100_UserMstRt.ColUserName01);
							if(1==AuthorityFG) {
								TB_MyDriverCd.setText("");
								TB_DriverCallName.setText("");
								TB_SetBinNo.setText("0");
								TB_DriverWHCD.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.WhList[1],GetWHCD,true));
								TB_DriverShippingCompanyCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.ShippingCompanyList[1],GetShippingCompanyCd,true));
								TB_DriverUserCd.setText(GetUserCd);
								TB_DriverUserName.setText(GetUserName01);
								TB_EntryDate.setText("");
								TB_UpdateDate.setText("");
								TB_EntryUser.setText("");
								TB_UpdateUser.setText("");
								KickFg	= true;
							}
							i=RowCount+1;
						}
					}
					if(KickFg) {
						((JFrame)DriverSearchSubFm[WT200_DriverSearchSubFm.RtJFrame]).setVisible(false);
						int row_count = tableModel_ms.getRowCount();
						for(int i=0;i<row_count;i++) {
							tableModel_ms.setValueAt(false, i, 0);
						}
					}
					
					RenewFg = true;
				}
			}
		});
		//俺の組検索ボタン押下時の挙動
		MyDriverMstSearchBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					((JFrame)MyDriverMstSubFm[WT200_MyDriverMstSubFm.RtJFrame]).setVisible(true);
					RenewFg = true;
				}
			}
		});
		
		//俺の組検索子画面登録ボタン押下時の挙動
		((JButton)MyDriverMstSubFm[WT200_MyDriverMstSubFm.EntryBtn]).addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					String SetMyDriverListCd	= "";
					String CheckMyDriverListCd	= B100_TextControl.Trim(TB_MyDriverListCd.getText());
					
					int RowCount	= ((DefaultTableModel)MyDriverMstSubFm[WT200_MyDriverMstSubFm.RtDefaultTableModel]).getRowCount();
					boolean KickFg = false;
					for(int i=0;i<RowCount;i++) {
						if((boolean)((DefaultTableModel)MyDriverMstSubFm[WT200_MyDriverMstSubFm.RtDefaultTableModel]).getValueAt(i, 0)) {
							SetMyDriverListCd	= ""+((DefaultTableModel)MyDriverMstSubFm[WT200_MyDriverMstSubFm.RtDefaultTableModel]).getValueAt(i, 1+M100_MyDriverMstRt.ColMyDriverListCd);
							KickFg	= true;
						}
					}
					
					
					if(KickFg) {
						((JFrame)MyDriverMstSubFm[WT200_MyDriverMstSubFm.RtJFrame]).setVisible(false);
						if(SetMyDriverListCd.equals(CheckMyDriverListCd)) {
							//編集対象リストに変更がなければ何もしない
							KickFg = false;
						}else {
							if(EntryCheck) {
								KickFg = false;
								int option = JOptionPane.showConfirmDialog(null, "修正中ですが変更内容破棄します？","更新確認", JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE);
								if (option == JOptionPane.YES_OPTION){
									KickFg = true;
								}else {
									
								}
							}
						}
						if(KickFg) {
							((JFrame)MyDriverMstSubFm[WT200_MyDriverMstSubFm.RtJFrame]).setVisible(false);
							((JFrame)DriverSearchSubFm[WT200_DriverSearchSubFm.RtJFrame]).setVisible(false);
							
							((JFrame)MyDriverMstSubFm[WT200_MyDriverMstSubFm.RtJFrame]).dispose();
							((JFrame)DriverSearchSubFm[WT200_DriverSearchSubFm.RtJFrame]).dispose();
							
							SetX=main_fm.getX();
							SetY=main_fm.getY();
			
							main_fm.setVisible(false);
							main_fm.dispose();
							MyDriverListRenewAndCreate(0,0,SetMyDriverListCd,"");
						}
					}
					RenewFg = true;
				}
			}
		});
		
		//モード切替ボタン押下時の挙動
		ModeChangeBtn.addActionListener(new AbstractAction(){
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
					
					((JFrame)MyDriverMstSubFm[WT200_MyDriverMstSubFm.RtJFrame]).setVisible(false);
					((JFrame)DriverSearchSubFm[WT200_DriverSearchSubFm.RtJFrame]).setVisible(false);
					
					((JFrame)MyDriverMstSubFm[WT200_MyDriverMstSubFm.RtJFrame]).dispose();
					((JFrame)DriverSearchSubFm[WT200_DriverSearchSubFm.RtJFrame]).dispose();
					
					SetX=main_fm.getX();
					SetY=main_fm.getY();
	
					main_fm.setVisible(false);
					main_fm.dispose();
					MyDriverListRenewAndCreate(0,0,"","");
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
					
					((JFrame)MyDriverMstSubFm[WT200_MyDriverMstSubFm.RtJFrame]).setVisible(false);
					((JFrame)DriverSearchSubFm[WT200_DriverSearchSubFm.RtJFrame]).setVisible(false);
					
					((JFrame)MyDriverMstSubFm[WT200_MyDriverMstSubFm.RtJFrame]).dispose();
					((JFrame)DriverSearchSubFm[WT200_DriverSearchSubFm.RtJFrame]).dispose();
					
					SetX=main_fm.getX();
					SetY=main_fm.getY();
	
					main_fm.setVisible(false);
					main_fm.dispose();
					WM100_MyDriverList_00_Search.MyDriverListSearch(0, 0);
				}
			}
		});
	}
	
	
	private static Object[][] MyDriverMstRt(
			String MyDriverListCd
			){
		ArrayList<String> SearchMyDriverListCd				= new ArrayList<String>();		//乗務員リストコード
		ArrayList<String> SearchMyDriverListName			= new ArrayList<String>();		//乗務員リスト名
		ArrayList<String> SearchUseWHCD						= new ArrayList<String>();		//利用ユーザー所属倉庫コード
		ArrayList<String> SearchUseWHName					= new ArrayList<String>();		//利用ユーザー所属倉庫名
		ArrayList<String> SearchUseShippingCompanyCd		= new ArrayList<String>();		//利用ユーザー所属運送会社CD
		ArrayList<String> SearchUseShippingCompanyName		= new ArrayList<String>();		//利用ユーザー所属運送会社名
		ArrayList<String> SearchUseUserCd					= new ArrayList<String>();		//利用ユーザーCD
		ArrayList<String> SearchUseUserName					= new ArrayList<String>();		//利用ユーザー名
		ArrayList<String> SearchEntryDateStr				= new ArrayList<String>();		//登録日開始
		ArrayList<String> SearchEntryDateEnd				= new ArrayList<String>();		//登録日終了
		ArrayList<String> SearchUpdateDateStr				= new ArrayList<String>();		//更新日開始
		ArrayList<String> SearchUpdateDateEnd				= new ArrayList<String>();		//更新日終了
		ArrayList<String> SearchEntryUser					= new ArrayList<String>();		//登録者
		ArrayList<String> SearchUpdateUser					= new ArrayList<String>();		//更新者
		boolean AllSearch	= false;
		
		if(null!=MyDriverListCd&&!"".equals(MyDriverListCd)) {SearchMyDriverListCd.add(B100_TextControl.Trim(MyDriverListCd));}
		
		Object[][] MyDriverMstRt	= M100_MyDriverMstRt.MyDriverMstRt(
				 SearchMyDriverListCd
				,SearchMyDriverListName	
				,SearchUseWHCD
				,SearchUseWHName
				,SearchUseShippingCompanyCd
				,SearchUseShippingCompanyName
				,SearchUseUserCd
				,SearchUseUserName
				,SearchEntryDateStr
				,SearchEntryDateEnd
				,SearchUpdateDateStr
				,SearchUpdateDateEnd
				,SearchEntryUser
				,SearchUpdateUser
				,AllSearch
				);
		
		return MyDriverMstRt;
	}
	
	private static Object[][] MyDriverListRt(
			 String GetSearchMyDriverListCd
			){
		ArrayList<String> SearchMyDriverListCd				= new ArrayList<String>();		//乗務員リストコード
		ArrayList<String> SearchMyDriverListName			= new ArrayList<String>();		//乗務員リスト名
		ArrayList<String> SearchUseWHCD						= new ArrayList<String>();		//利用者所属倉庫コード
		ArrayList<String> SearchUseWHName					= new ArrayList<String>();		//利用者所属倉庫名
		ArrayList<String> SearchUseShippingCompanyCd		= new ArrayList<String>();		//利用者所属運送会社CD
		ArrayList<String> SearchUseShippingCompanyName		= new ArrayList<String>();		//利用者所属運送会社名
		ArrayList<String> SearchUseUserCd					= new ArrayList<String>();		//利用者CD
		ArrayList<String> SearchUseUserName					= new ArrayList<String>();		//利用者名
		ArrayList<String> SearchMyDriverCd					= new ArrayList<String>();		//乗務員呼出しコード
		ArrayList<String> SearchDriverWHCD					= new ArrayList<String>();		//乗務員所属倉庫コード
		ArrayList<String> SearchDriverWHName				= new ArrayList<String>();		//乗務員所属倉庫名
		ArrayList<String> SearchDriverShippingCompanyCd		= new ArrayList<String>();		//乗務員所属運送会社CD
		ArrayList<String> SearchDriverShippingCompanyName	= new ArrayList<String>();		//乗務員所属運送会社名
		ArrayList<String> SearchDriverUserCd				= new ArrayList<String>();		//乗務員CD
		ArrayList<String> SearchDriverUserName				= new ArrayList<String>();		//乗務員名
		ArrayList<String> SearchDriverCallName				= new ArrayList<String>();		//乗務員呼称
		ArrayList<Integer> SearchSetBinNo					= new ArrayList<Integer>();		//二次配車便NO
		ArrayList<String> SearchEntryDateStr				= new ArrayList<String>();		//登録日開始
		ArrayList<String> SearchEntryDateEnd				= new ArrayList<String>();		//登録日終了
		ArrayList<String> SearchUpdateDateStr				= new ArrayList<String>();		//更新日開始
		ArrayList<String> SearchUpdateDateEnd				= new ArrayList<String>();		//更新日終了
		ArrayList<String> SearchEntryUser					= new ArrayList<String>();		//登録者
		ArrayList<String> SearchUpdateUser					= new ArrayList<String>();		//更新者
		boolean AllSearch = false;
				
		GetSearchMyDriverListCd				= B100_TextControl.Trim(GetSearchMyDriverListCd);
		
		if(!"".equals(GetSearchMyDriverListCd				)){SearchMyDriverListCd.add(GetSearchMyDriverListCd);}
		
		Object[][] MyDriverListRt = M100_MyDriverListRt.MyDriverListRt(
						 SearchMyDriverListCd
						,SearchMyDriverListName
						,SearchUseWHCD
						,SearchUseWHName
						,SearchUseShippingCompanyCd
						,SearchUseShippingCompanyName
						,SearchUseUserCd
						,SearchUseUserName
						,SearchMyDriverCd
						,SearchDriverWHCD
						,SearchDriverWHName
						,SearchDriverShippingCompanyCd
						,SearchDriverShippingCompanyName
						,SearchDriverUserCd
						,SearchDriverUserName
						,SearchDriverCallName
						,SearchSetBinNo
						,SearchEntryDateStr
						,SearchEntryDateEnd
						,SearchUpdateDateStr
						,SearchUpdateDateEnd
						,SearchEntryUser
						,SearchUpdateUser
						,AllSearch
						);
		
		return MyDriverListRt;
	}
	
}