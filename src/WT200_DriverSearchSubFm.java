import java.awt.Font;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

public class WT200_DriverSearchSubFm{
	//検索子画面として乗務員マスタ検索する
	//業務系の画面から召喚される
	static boolean RenewFg;
	
	static final int RtJFrame				= 0;
	static final int RtDefaultTableModel	= 1;
	static final int RtJTable				= 2;
	static final int EntryBtn				= 3;
	
	public static Object[] DriverSearchSubFm(int x,int y,String BackGroundColor){
		RenewFg=false;
		
		final JFrame Driver_fm 	= B100_FrameParts.FrameCreate(x+10,y+10,800,750,"Corgi00乗務員検索　WT200_DriverSearchSubFm",BackGroundColor);
		JLabel 	DriverUserinfo 	= B100_FrameParts.UserInfo();
		JButton DriverExit_btn 	= B100_FrameParts.ExitBtn();
		JButton DriverEntry_btn 	= B100_FrameParts.EntryBtn();
		
		Driver_fm.add(DriverUserinfo);
		Driver_fm.add(DriverExit_btn);
		
		JButton DriverSnapshotBtn = B100_FrameParts.SnapshotBtn();
		Driver_fm.add(DriverSnapshotBtn);
		//スナップショットボタン押下時の挙動
		DriverSnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(DriverSnapshotBtn,"Corgi00乗務員検索.png");
			}
		});
		Driver_fm.add(DriverEntry_btn);
		Object[][] DefinitionRt	= M100_UserMstRt.DefinitionRt();
		
		JLabel LB_SearchWHCD				= B100_FrameParts.JLabelSet(  0, 25,100,20,DefinitionRt[M100_UserMstRt.ColSearchWHCD][5]					+":"	,	11,1);
		JLabel LB_SearchShippingCompanyCd	= B100_FrameParts.JLabelSet(  0, 50,100,20,DefinitionRt[M100_UserMstRt.ColSearchShippingCompanyCd][5]	+":"	,	11,1);
		JLabel LB_SearchUserCd				= B100_FrameParts.JLabelSet(  0, 75,100,20,DefinitionRt[M100_UserMstRt.ColSearchUserCd][5]				+":"	,	11,1);
		JLabel LB_SearchUserName			= B100_FrameParts.JLabelSet(  0,100,100,20,DefinitionRt[M100_UserMstRt.ColSearchUserName][5]			+":"	,	11,1);
		JLabel LB_SearchAuthorityFG			= B100_FrameParts.JLabelSet(  0,125,100,20,DefinitionRt[M100_UserMstRt.ColSearchAuthorityFG][5]			+":"	,	11,1);
		
		final JComboBox  TB_SearchWHCD				= B100_FrameParts.JComboBoxSet( 100, 25,200,20,B100_DefaultVariable.SearchWhList[0],11);	//所属倉庫
		final JComboBox  TB_SearchShippingCompanyCd	= B100_FrameParts.JComboBoxSet( 100, 50,200,20,B100_DefaultVariable.SearchShippingCompanyList[0],11);	//所属会社
		final JTextField TB_SearchUserCd			= B100_FrameParts.JTextFieldSet(100, 75,100,20,"",11,0);	//ユーザーCD
		final JTextField TB_SearchUserName			= B100_FrameParts.JTextFieldSet(100,100,100,20,"",11,0);	//ユーザー名
		final JComboBox  TB_SearchAuthorityFG		= B100_FrameParts.JComboBoxSet( 100,125,150,20,B100_DefaultVariable.SearchAuthorityFG[0],11);	//権限
		
		JLabel LB2_SearchWHCD				= B100_FrameParts.JLabelSet(300, 25,100,20,"",				11,0);
		JLabel LB2_SearchShippingCompanyCd	= B100_FrameParts.JLabelSet(300, 50,100,20,"",				11,0);
		JLabel LB2_SearchUserCd				= B100_FrameParts.JLabelSet(200, 75,100,20,B100_DefaultVariable.SearchExact,		11,0);
		JLabel LB2_SearchUserName			= B100_FrameParts.JLabelSet(200,100,100,20,B100_DefaultVariable.SearchPartial,	11,0);
		JLabel LB2_SearchAuthorityFG		= B100_FrameParts.JLabelSet(250,125,100,20,"",				11,0);
		
		JButton DriverSearchKickBtn			= B100_FrameParts.BtnSet(	 100,150,100,20,"検索",11);
		
		TB_SearchAuthorityFG.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchAuthorityFG[1],"1",true));
		TB_SearchAuthorityFG.setEditable(false);
		
		Driver_fm.add(LB_SearchWHCD);
		Driver_fm.add(LB_SearchShippingCompanyCd);
		Driver_fm.add(LB_SearchUserCd);
		Driver_fm.add(LB_SearchUserName);
		Driver_fm.add(LB_SearchAuthorityFG);
		
		Driver_fm.add(TB_SearchWHCD);
		Driver_fm.add(TB_SearchShippingCompanyCd);
		Driver_fm.add(TB_SearchUserCd);
		Driver_fm.add(TB_SearchUserName);
		Driver_fm.add(TB_SearchAuthorityFG);
		
		Driver_fm.add(LB2_SearchWHCD);
		Driver_fm.add(LB2_SearchShippingCompanyCd);
		Driver_fm.add(LB2_SearchUserCd);
		Driver_fm.add(LB2_SearchUserName);
		Driver_fm.add(LB2_SearchAuthorityFG);
		
		Driver_fm.add(DriverSearchKickBtn);
		
		Object[][] RtUserMstRt = M100_UserMstRt.RtUserMstRt();
		
		String[] columnNamesDriver = new String[RtUserMstRt.length+1];
		
		columnNamesDriver[0] = "Fg";
		for(int i=0;i<RtUserMstRt.length;i++) {
			columnNamesDriver[1+(int)RtUserMstRt[i][1]] = ""+RtUserMstRt[i][3];
		}
		
		//編集可能カラム1列目のみ
		final DefaultTableModel tableModel_msDriver = new B100_TableControl.MyTableModel00(columnNamesDriver,0);
		
		final JTable tbDriver = new JTable(tableModel_msDriver);
		tbDriver.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		tbDriver.setRowHeight(20*A00000_Main.Mul/A00000_Main.Div);
		tbDriver.setFont(new Font(A00000_Main.DefaultFont, Font.PLAIN, 12*A00000_Main.Mul/A00000_Main.Div));
		
		DefaultTableColumnModel columnModelDriver
		= (DefaultTableColumnModel)tbDriver.getColumnModel();
		
		//列幅初期設定 表示位置設定
		TableColumn column = null;
		
		column = columnModelDriver.getColumn( 0);	column.setPreferredWidth( 30*A00000_Main.Mul/A00000_Main.Div);	//FG
		
		for(int i=0;i<RtUserMstRt.length;i++) {
			if("int".equals((String)RtUserMstRt[i][2])||"float".equals((String)RtUserMstRt[i][2])) {
				column = columnModelDriver.getColumn(1+(int)RtUserMstRt[i][1]);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRenderer());
			}else {
				column = columnModelDriver.getColumn(1+(int)RtUserMstRt[i][1]);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
			}
		}
		
		//スクロール用設定
		JScrollPane scpnDriver = B100_FrameParts.JScrollPaneSet(10,225,760,380,tbDriver);
		Driver_fm.add(scpnDriver);
		
		RenewFg=true;
		
		//検索ボタン押下時の挙動
		DriverSearchKickBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int RowCount = tableModel_msDriver.getRowCount();
					for(int i=0;i<RowCount;i++) {
						tableModel_msDriver.removeRow(0);
					}
					
					String GetSearchWHCD				= B100_DefaultVariable.SearchWhList[1][TB_SearchWHCD.getSelectedIndex()];
					String GetSearchShippingCompanyCd	= B100_DefaultVariable.SearchShippingCompanyList[1][TB_SearchShippingCompanyCd.getSelectedIndex()];
					String GetSearchUserCd				= TB_SearchUserCd.getText();
					String GetSearchUserName			= TB_SearchUserName.getText();
					String GetSearchAuthorityFG			= B100_DefaultVariable.SearchAuthorityFG[1][TB_SearchAuthorityFG.getSelectedIndex()];
					
					Object[][] UserMstRt= UserMstRt(
												GetSearchWHCD,
												GetSearchShippingCompanyCd,
												GetSearchUserCd,
												GetSearchUserName,
												GetSearchAuthorityFG
												);
					for(int i=0;i<UserMstRt.length;i++) {
						Object[] SetOb = new Object[UserMstRt[i].length+1];
						SetOb[0] = false;
						for(int i01=0;i01<UserMstRt[i].length;i01++) {
							SetOb[i01+1] = ""+UserMstRt[i][i01];
						}
						tableModel_msDriver.addRow(SetOb);
					}
					Driver_fm.setVisible(true);
					RenewFg = true;
				}
			}
		});
		
		//チェックボックス操作時の挙動
		tableModel_msDriver.addTableModelListener(new TableModelListener(){
			public void tableChanged(TableModelEvent e){
				if(RenewFg) {
					RenewFg = false;
					int row_count = tbDriver.getRowCount();
					Boolean setBL=Boolean.valueOf(false);
					for(int i=0;i<row_count;i++){
						if(i!=e.getFirstRow()){
							tableModel_msDriver.setValueAt(setBL, i, 0);
						}else {
	
						}
					}
					RenewFg = true;
				}
			}
		});
		
		DriverExit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				Driver_fm.setVisible(false);
			}
		});
		Object[] Rt = {
				Driver_fm
				,tableModel_msDriver
				,tbDriver
				,DriverEntry_btn
				};
		return Rt;
	}
	
	private static Object[][] UserMstRt(
			String GetSearchWHCD,
			String GetSearchShippingCompanyCd,
			String GetSearchUserCd,
			String GetSearchUserName,
			String GetSearchAuthorityFG
			){
		ArrayList<String> SearchWHCD = new ArrayList<String>();
		ArrayList<String> SearchShippingCompanyCd = new ArrayList<String>();
		ArrayList<String> SearchAuthorityFG = new ArrayList<String>();
		ArrayList<String> SearchUserCd = new ArrayList<String>();
		ArrayList<String> SearchUserName = new ArrayList<String>();
		ArrayList<String> SearchCarCd = new ArrayList<String>();
		ArrayList<String> SearchCarName = new ArrayList<String>();
		ArrayList<String> SearchPost = new ArrayList<String>();
		ArrayList<String> SearchAdd = new ArrayList<String>();
		ArrayList<String> SearchTel = new ArrayList<String>();
		ArrayList<String> SearchFax = new ArrayList<String>();
		ArrayList<String> SearchMail = new ArrayList<String>();
		ArrayList<String> SearchCom = new ArrayList<String>();
		ArrayList<String> SearchDelFg = new ArrayList<String>();
		boolean AllSearch = true;
		
		GetSearchWHCD				= B100_TextControl.Trim(GetSearchWHCD);
		GetSearchShippingCompanyCd	= B100_TextControl.Trim(GetSearchShippingCompanyCd);
		GetSearchUserCd				= B100_TextControl.Trim(GetSearchUserCd);
		GetSearchUserName			= B100_TextControl.Trim(GetSearchUserName);
		GetSearchAuthorityFG		= B100_TextControl.Trim(GetSearchAuthorityFG);
		
		if(!"".equals(GetSearchWHCD				)){SearchWHCD.add(GetSearchWHCD);}
		if(!"".equals(GetSearchShippingCompanyCd)){SearchShippingCompanyCd.add(GetSearchShippingCompanyCd);}
		if(!"".equals(GetSearchUserCd			)){SearchUserCd.add(GetSearchUserCd);}
		if(!"".equals(GetSearchUserName			)){SearchUserName.add(GetSearchUserName);}
		if(!"".equals(GetSearchAuthorityFG		)){SearchAuthorityFG.add(GetSearchAuthorityFG);}
		
		Object[][] UserMstRt = M100_UserMstRt.UserMstRt(
				SearchWHCD,
				SearchShippingCompanyCd,
				SearchAuthorityFG,
				SearchUserCd,
				SearchUserName,
				SearchCarCd,
				SearchCarName,
				SearchPost,
				SearchAdd,
				SearchTel,
				SearchFax,
				SearchMail,
				SearchCom,
				SearchDelFg,
				AllSearch);
		
		return UserMstRt;
	}
}