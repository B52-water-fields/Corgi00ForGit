import java.awt.Font;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

public class WT200_MyDriverListSubFm{
	static boolean RenewFg;
	
	static int SetX;
	static int SetY;
	
	static final int RtJFrame				= 0;
	static final int RtDefaultTableModel	= 1;
	static final int RtJTable				= 2;
	static final int EntryBtn				= 3;
	
	public static Object[] MyDriverListSubFm(int x,int y,String MyDriverListCd,String BackGroundColor){
		RenewFg=false;
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		
		if(null==MyDriverListCd) {MyDriverListCd="";}
		if(null==BackGroundColor) {BackGroundColor="";}
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,1300,750,"Corgi00俺の構成員検索　WT200_MyDriverListSubFm",BackGroundColor);
		JLabel 	Userinfo 	= B100_FrameParts.UserInfo();
		JButton Exit_btn 	= B100_FrameParts.ExitBtn();
		JButton Entry_btn 	= B100_FrameParts.EntryBtn();
		
		main_fm.add(Userinfo);
		main_fm.add(Exit_btn);
		
		JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
		main_fm.add(SnapshotBtn);
		//スナップショットボタン押下時の挙動
		SnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00俺の構成員検索.png");
			}
		});
		main_fm.add(Entry_btn);
		
		//検索条件パネル
		JPanel PN_Search = B100_FrameParts.JPanelSet(		 10, 40,1260,200,"White");
		JLabel PN_SearchLabel = B100_FrameParts.JLabelSet(	 10,  0, 150, 20,"検索条件",11,0);
		PN_Search.add(PN_SearchLabel);
		main_fm.add(PN_Search);
		
		Object[][] DefinitionRt			= M100_MyDriverListRt.DefinitionRt();
		
		JLabel LB_SearchMyDriverListCd				= B100_FrameParts.JLabelSet(  0, 25,150,20,(String)DefinitionRt[M100_MyDriverListRt.ColSearchMyDriverListCd][5]				+":"	,11,1);
		JLabel LB_SearchMyDriverListName			= B100_FrameParts.JLabelSet(  0, 50,150,20,(String)DefinitionRt[M100_MyDriverListRt.ColSearchMyDriverListName][5]				+":"	,11,1);
		JLabel LB_SearchUseWHCD						= B100_FrameParts.JLabelSet(  0, 75,150,20,(String)DefinitionRt[M100_MyDriverListRt.ColSearchUseWHCD][5]						+":"	,11,1);
		JLabel LB_SearchUseShippingCompanyCd		= B100_FrameParts.JLabelSet(  0,100,150,20,(String)DefinitionRt[M100_MyDriverListRt.ColSearchUseShippingCompanyCd][5]			+":"	,11,1);
		JLabel LB_SearchUseShippingCompanyName		= B100_FrameParts.JLabelSet(  0,125,150,20,(String)DefinitionRt[M100_MyDriverListRt.ColSearchUseShippingCompanyName][5]		+":"	,11,1);
		JLabel LB_SearchUseUserCd					= B100_FrameParts.JLabelSet(  0,150,150,20,(String)DefinitionRt[M100_MyDriverListRt.ColSearchUseUserCd][5]						+":"	,11,1);
		JLabel LB_SearchUseUserName					= B100_FrameParts.JLabelSet(  0,175,150,20,(String)DefinitionRt[M100_MyDriverListRt.ColSearchUseUserName][5]					+":"	,11,1);
		
		JLabel LB_SearchMyDriverCd					= B100_FrameParts.JLabelSet(400, 25,150,20,(String)DefinitionRt[M100_MyDriverListRt.ColSearchMyDriverCd][5]						+":"	,11,1);
		JLabel LB_SearchDriverWHCD					= B100_FrameParts.JLabelSet(400, 50,150,20,(String)DefinitionRt[M100_MyDriverListRt.ColSearchDriverWHCD][5]						+":"	,11,1);
		JLabel LB_SearchDriverShippingCompanyCd		= B100_FrameParts.JLabelSet(400, 75,150,20,(String)DefinitionRt[M100_MyDriverListRt.ColSearchDriverShippingCompanyCd][5]		+":"	,11,1);
		JLabel LB_SearchDriverShippingCompanyName	= B100_FrameParts.JLabelSet(400,100,150,20,(String)DefinitionRt[M100_MyDriverListRt.ColSearchDriverShippingCompanyName][5]	+":"	,11,1);
		JLabel LB_SearchDriverUserCd				= B100_FrameParts.JLabelSet(400,125,150,20,(String)DefinitionRt[M100_MyDriverListRt.ColSearchDriverUserCd][5]					+":"	,11,1);
		JLabel LB_SearchDriverUserName				= B100_FrameParts.JLabelSet(400,150,150,20,(String)DefinitionRt[M100_MyDriverListRt.ColSearchDriverUserName][5]				+":"	,11,1);
		JLabel LB_SearchDriverCallName				= B100_FrameParts.JLabelSet(400,175,150,20,(String)DefinitionRt[M100_MyDriverListRt.ColSearchDriverCallName][5]				+":"	,11,1);
		
		JLabel LB_SearchEntryDate					= B100_FrameParts.JLabelSet(800, 25,100,20,(String)DefinitionRt[M100_MyDriverListRt.ColSearchEntryDateStr][5]					+":"	,11,1);
		JLabel LB_SearchUpdateDate					= B100_FrameParts.JLabelSet(800, 50,100,20,(String)DefinitionRt[M100_MyDriverListRt.ColSearchUpdateDateStr][5]					+":"	,11,1);
		JLabel LB_SearchEntryUser					= B100_FrameParts.JLabelSet(800, 75,100,20,(String)DefinitionRt[M100_MyDriverListRt.ColSearchEntryUser][5]						+":"	,11,1);
		JLabel LB_SearchUpdateUser					= B100_FrameParts.JLabelSet(800,100,100,20,(String)DefinitionRt[M100_MyDriverListRt.ColSearchUpdateUser][5]						+":"	,11,1);
		
		final JTextField TB_SearchMyDriverListCd			= B100_FrameParts.JTextFieldSet(				150, 25,100,20,"",11,0);
		final JTextField TB_SearchMyDriverListName			= B100_FrameParts.JTextFieldSet(				150, 50,100,20,"",11,0);
		final JComboBox TB_SearchUseWHCD					= B100_FrameParts.JComboBoxSet( 				150, 75,250,20,B100_DefaultVariable.SearchWhList[0],11);
		final JTextField TB_SearchUseShippingCompanyCd		= B100_FrameParts.JTextFieldSet(				150,100,100,20,"",11,0);
		final JTextField TB_SearchUseShippingCompanyName	= B100_FrameParts.JTextFieldSet(				150,125,100,20,"",11,0);
		final JTextField TB_SearchUseUserCd					= B100_FrameParts.JTextFieldSet(				150,150,100,20,"",11,0);
		final JTextField TB_SearchUseUserName				= B100_FrameParts.JTextFieldSet(				150,175,100,20,"",11,0);
		
		final JTextField TB_SearchMyDriverCd				= B100_FrameParts.JTextFieldSet(				550, 25,100,20,"",11,0);
		final JComboBox TB_SearchDriverWHCD					= B100_FrameParts.JComboBoxSet( 				550, 50,250,20,B100_DefaultVariable.SearchWhList[0],11);
		final JTextField TB_SearchDriverShippingCompanyCd	= B100_FrameParts.JTextFieldSet(				550, 75,100,20,"",11,0);
		final JTextField TB_SearchDriverShippingCompanyName	= B100_FrameParts.JTextFieldSet(				550,100,100,20,"",11,0);
		final JTextField TB_SearchDriverUserCd				= B100_FrameParts.JTextFieldSet(				550,125,100,20,"",11,0);
		final JTextField TB_SearchDriverUserName			= B100_FrameParts.JTextFieldSet(				550,150,100,20,"",11,0);
		final JTextField TB_SearchDriverCallName			= B100_FrameParts.JTextFieldSet(				550,175,100,20,"",11,0);
		
		final JFormattedTextField TB_SearchEntryDateStr		= B100_FrameParts.JFormattedTextFieldSet(	900, 25,110,20,"",10,0,"YYYY/MM/DD HH:MM:SS");
		final JFormattedTextField TB_SearchEntryDateEnd		= B100_FrameParts.JFormattedTextFieldSet(  1070, 25,110,20,"",10,0,"YYYY/MM/DD HH:MM:SS");
		final JFormattedTextField TB_SearchUpdateDateStr	= B100_FrameParts.JFormattedTextFieldSet(	900, 50,110,20,"",10,0,"YYYY/MM/DD HH:MM:SS");
		final JFormattedTextField TB_SearchUpdateDateEnd	= B100_FrameParts.JFormattedTextFieldSet(  1070, 50,110,20,"",10,0,"YYYY/MM/DD HH:MM:SS");
		final JTextField TB_SearchEntryUser					= B100_FrameParts.JTextFieldSet(				900, 75,150,20,"",11,0);
		final JTextField TB_SearchUpdateUser				= B100_FrameParts.JTextFieldSet(				900,100,150,20,"",11,0);
		
		TB_SearchUseWHCD.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchWhList[1],A00000_Main.ClWh,true));
		
		//検索・条件クリア
        JButton SearchBtn       = B100_FrameParts.BtnSet(900,175,100,20,"検索",11);
        JButton SearchCrearBtn  = B100_FrameParts.BtnSet(900,125,100,20,"条件クリア",10);

        PN_Search.add(SearchBtn);
        PN_Search.add(SearchCrearBtn);
        
		JLabel LB2_SearchMyDriverListCd				= B100_FrameParts.JLabelSet(250, 25, 60,20,B100_DefaultVariable.SearchExact		,11,0);
		JLabel LB2_SearchMyDriverListName			= B100_FrameParts.JLabelSet(250, 50, 60,20,B100_DefaultVariable.SearchPartial	,11,0);
		JLabel LB2_SearchUseShippingCompanyCd		= B100_FrameParts.JLabelSet(250,100, 60,20,B100_DefaultVariable.SearchExact		,11,0);
		JLabel LB2_SearchUseShippingCompanyName		= B100_FrameParts.JLabelSet(250,125, 60,20,B100_DefaultVariable.SearchPartial	,11,0);
		JLabel LB2_SearchUseUserCd					= B100_FrameParts.JLabelSet(250,150, 60,20,B100_DefaultVariable.SearchExact		,11,0);
		JLabel LB2_SearchUseUserName				= B100_FrameParts.JLabelSet(250,175, 60,20,B100_DefaultVariable.SearchPartial	,11,0);
		
		JLabel LB2_SearchMyDriverCd					= B100_FrameParts.JLabelSet(650, 25, 60,20,B100_DefaultVariable.SearchPartial	,11,0);
		JLabel LB2_SearchDriverShippingCompanyCd	= B100_FrameParts.JLabelSet(650, 75, 60,20,B100_DefaultVariable.SearchExact		,11,0);
		JLabel LB2_SearchDriverShippingCompanyName	= B100_FrameParts.JLabelSet(650,100, 60,20,B100_DefaultVariable.SearchPartial	,11,0);
		JLabel LB2_SearchDriverUserCd				= B100_FrameParts.JLabelSet(650,125, 60,20,B100_DefaultVariable.SearchExact		,11,0);
		JLabel LB2_SearchDriverUserName				= B100_FrameParts.JLabelSet(650,150, 60,20,B100_DefaultVariable.SearchPartial	,11,0);
		JLabel LB2_SearchDriverCallName				= B100_FrameParts.JLabelSet(650,175, 60,20,B100_DefaultVariable.SearchPartial	,11,0);
		
		JLabel LB2_SearchEntryDate					= B100_FrameParts.JLabelSet(1050, 25, 20,20,B100_DefaultVariable.SearchFromTo	,11,2);
		JLabel LB2_SearchUpdateDate					= B100_FrameParts.JLabelSet(1050, 50, 20,20,B100_DefaultVariable.SearchFromTo	,11,2);
		JLabel LB2_SearchEntryUser					= B100_FrameParts.JLabelSet(1050, 75, 60,20,B100_DefaultVariable.SearchPartial	,11,0);
		JLabel LB2_SearchUpdateUser					= B100_FrameParts.JLabelSet(1050,100, 60,20,B100_DefaultVariable.SearchPartial	,11,0);
		
		JButton TB_SearchEntryDateStrAfterBtn   	= B100_FrameParts.BtnSet(1010, 25,40,10,"▲",6);
        JButton TB_SearchEntryDateEndAfterBtn   	= B100_FrameParts.BtnSet(1180, 25,40,10,"▲",6);
        JButton TB_SearchUpdateDateStrAfterBtn   	= B100_FrameParts.BtnSet(1010, 50,40,10,"▲",6);
        JButton TB_SearchUpdateDateEndAfterBtn   	= B100_FrameParts.BtnSet(1180, 50,40,10,"▲",6);
        
        JButton TB_SearchEntryDateStrBeforeBtn   	= B100_FrameParts.BtnSet(1010, 35,40,10,"▼",6);
        JButton TB_SearchEntryDateEndBeforeBtn   	= B100_FrameParts.BtnSet(1180, 35,40,10,"▼",6);
        JButton TB_SearchUpdateDateStrBeforeBtn   	= B100_FrameParts.BtnSet(1010, 60,40,10,"▼",6);
        JButton TB_SearchUpdateDateEndBeforeBtn   	= B100_FrameParts.BtnSet(1180, 60,40,10,"▼",6);
        
        PN_Search.add(TB_SearchEntryDateStrAfterBtn);
        PN_Search.add(TB_SearchEntryDateEndAfterBtn);
        PN_Search.add(TB_SearchUpdateDateStrAfterBtn);
        PN_Search.add(TB_SearchUpdateDateEndAfterBtn);
        
        PN_Search.add(TB_SearchEntryDateStrBeforeBtn);
        PN_Search.add(TB_SearchEntryDateEndBeforeBtn);
        PN_Search.add(TB_SearchUpdateDateStrBeforeBtn);
        PN_Search.add(TB_SearchUpdateDateEndBeforeBtn);
        
        TB_SearchEntryDateStrAfterBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.AfterDateTimeSet(TB_SearchEntryDateStr);
			}
		});
        TB_SearchEntryDateEndAfterBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.AfterDateTimeSet(TB_SearchEntryDateEnd);
			}
		});
        TB_SearchUpdateDateStrAfterBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.AfterDateTimeSet(TB_SearchUpdateDateStr);
			}
		});
        TB_SearchUpdateDateEndAfterBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.AfterDateTimeSet(TB_SearchUpdateDateEnd);
			}
		});
        
        TB_SearchEntryDateStrBeforeBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.BeforeDateTimeSet(TB_SearchEntryDateStr);
			}
		});
        TB_SearchEntryDateEndBeforeBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.BeforeDateTimeSet(TB_SearchEntryDateEnd);
			}
		});
        TB_SearchUpdateDateStrBeforeBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.BeforeDateTimeSet(TB_SearchUpdateDateStr);
			}
		});
        TB_SearchUpdateDateEndBeforeBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.BeforeDateTimeSet(TB_SearchUpdateDateEnd);
			}
		});
		
        PN_Search.add(LB_SearchMyDriverListCd);
        PN_Search.add(LB_SearchMyDriverListName);
        PN_Search.add(LB_SearchUseWHCD);
        PN_Search.add(LB_SearchUseShippingCompanyCd);
        PN_Search.add(LB_SearchUseShippingCompanyName);
        PN_Search.add(LB_SearchUseUserCd);
        PN_Search.add(LB_SearchUseUserName);
		
        PN_Search.add(LB_SearchMyDriverCd);
        PN_Search.add(LB_SearchDriverWHCD);
        PN_Search.add(LB_SearchDriverShippingCompanyCd);
        PN_Search.add(LB_SearchDriverShippingCompanyName);
        PN_Search.add(LB_SearchDriverUserCd);
        PN_Search.add(LB_SearchDriverUserName);
        PN_Search.add(LB_SearchDriverCallName);
		
        PN_Search.add(LB_SearchEntryDate);
        PN_Search.add(LB_SearchUpdateDate);
        PN_Search.add(LB_SearchEntryUser);
        PN_Search.add(LB_SearchUpdateUser);
		
        PN_Search.add(TB_SearchMyDriverListCd);
        PN_Search.add(TB_SearchMyDriverListName);
        PN_Search.add(TB_SearchUseWHCD);
        PN_Search.add(TB_SearchUseShippingCompanyCd);
        PN_Search.add(TB_SearchUseShippingCompanyName);
        PN_Search.add(TB_SearchUseUserCd);
        PN_Search.add(TB_SearchUseUserName);
		
        PN_Search.add(TB_SearchMyDriverCd);
        PN_Search.add(TB_SearchDriverWHCD);
        PN_Search.add(TB_SearchDriverShippingCompanyCd);
        PN_Search.add(TB_SearchDriverShippingCompanyName);
        PN_Search.add(TB_SearchDriverUserCd);
        PN_Search.add(TB_SearchDriverUserName);
        PN_Search.add(TB_SearchDriverCallName);
		
        PN_Search.add(TB_SearchEntryDateStr);
        PN_Search.add(TB_SearchEntryDateEnd);
        PN_Search.add(TB_SearchUpdateDateStr);
        PN_Search.add(TB_SearchUpdateDateEnd);
        PN_Search.add(TB_SearchEntryUser);
        PN_Search.add(TB_SearchUpdateUser);
		
        PN_Search.add(LB2_SearchMyDriverListCd);
        PN_Search.add(LB2_SearchMyDriverListName);
        PN_Search.add(LB2_SearchUseShippingCompanyCd);
        PN_Search.add(LB2_SearchUseShippingCompanyName);
        PN_Search.add(LB2_SearchUseUserCd);
        PN_Search.add(LB2_SearchUseUserName);
		
        PN_Search.add(LB2_SearchMyDriverCd);
        PN_Search.add(LB2_SearchDriverShippingCompanyCd);
        PN_Search.add(LB2_SearchDriverShippingCompanyName);
        PN_Search.add(LB2_SearchDriverUserCd);
        PN_Search.add(LB2_SearchDriverUserName);
        PN_Search.add(LB2_SearchDriverCallName);
		
        PN_Search.add(LB2_SearchEntryDate);
        PN_Search.add(LB2_SearchUpdateDate);
        PN_Search.add(LB2_SearchEntryUser);
        PN_Search.add(LB2_SearchUpdateUser);
		
        PN_Search.add(TB_SearchEntryDateStrAfterBtn);
        PN_Search.add(TB_SearchEntryDateEndAfterBtn);
        PN_Search.add(TB_SearchUpdateDateStrAfterBtn);
        PN_Search.add(TB_SearchUpdateDateEndAfterBtn);
        
        PN_Search.add(TB_SearchEntryDateStrBeforeBtn);
        PN_Search.add(TB_SearchEntryDateEndBeforeBtn);
        PN_Search.add(TB_SearchUpdateDateStrBeforeBtn);
        PN_Search.add(TB_SearchUpdateDateEndBeforeBtn);
        
        if(!"".equals(MyDriverListCd)) {
        	Object[][] MyDriverMstRt	= MyDriverMstRt(MyDriverListCd);
        	
        	if(1==MyDriverMstRt.length) {
        		String GetMyDriverListCd			= (String)MyDriverMstRt[0][M100_MyDriverMstRt.ColMyDriverListCd];			//乗務員リストコード
        		String GetMyDriverListName			= (String)MyDriverMstRt[0][M100_MyDriverMstRt.ColMyDriverListName];			//乗務員リスト名
        		String GetUseWHCD					= (String)MyDriverMstRt[0][M100_MyDriverMstRt.ColUseWHCD];					//利用者所属倉庫コード
        		String GetUseWHName					= (String)MyDriverMstRt[0][M100_MyDriverMstRt.ColUseWHName];					//利用者所属倉庫名
        		String GetUseShippingCompanyCd		= (String)MyDriverMstRt[0][M100_MyDriverMstRt.ColUseShippingCompanyCd];		//利用者所属運送会社CD
        		String GetUseShippingCompanyName	= (String)MyDriverMstRt[0][M100_MyDriverMstRt.ColUseShippingCompanyName];	//利用者所属運送会社名
        		String GetUseUserCd					= (String)MyDriverMstRt[0][M100_MyDriverMstRt.ColUseUserCd];					//利用者CD
        		String GetUseUserName				= (String)MyDriverMstRt[0][M100_MyDriverMstRt.ColUseUserName];				//利用者名
        		
        		TB_SearchMyDriverListCd.setText(GetMyDriverListCd);
        		TB_SearchMyDriverListName.setText(GetMyDriverListName);
        		TB_SearchUseWHCD.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchWhList[1],GetUseWHCD,true));
        		TB_SearchUseShippingCompanyCd.setText(GetUseShippingCompanyCd);
        		TB_SearchUseShippingCompanyName.setText(GetUseShippingCompanyName);
        		TB_SearchUseUserCd.setText(GetUseUserCd);
        		TB_SearchUseUserName.setText(GetUseUserName);
        		
        		TB_SearchMyDriverListCd.setEnabled(false);
        		TB_SearchMyDriverListName.setEnabled(false);
        		TB_SearchUseWHCD.setEnabled(false);
        		TB_SearchUseShippingCompanyCd.setEnabled(false);
        		TB_SearchUseShippingCompanyName.setEnabled(false);
        		TB_SearchUseUserCd.setEnabled(false);
        		TB_SearchUseUserName.setEnabled(false);
        	}
        }
        
        Object[][] RtMyDriverListRt	= M100_MyDriverListRt.RtMyDriverListRt();
		
		String[] columnNames01 = new String[RtMyDriverListRt.length+1];
		
		columnNames01[0] = "Fg";
		for(int i=0;i<RtMyDriverListRt.length;i++) {
			columnNames01[1+(int)RtMyDriverListRt[i][1]] = ""+RtMyDriverListRt[i][3];
		}
		
		//編集可能カラムの指定
		B100_TableControl.RenewTgt = new int[1];
		B100_TableControl.RenewTgt[0] = 0;
		final DefaultTableModel MainFmTableModel = new B100_TableControl.MyTableModel01(columnNames01,0);
		
		final JTable tb01 = new JTable(MainFmTableModel);
		tb01.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		tb01.setRowHeight(20*A00000_Main.Mul/A00000_Main.Div);
		tb01.setFont(new Font(A00000_Main.DefaultFont, Font.PLAIN, 12*A00000_Main.Mul/A00000_Main.Div));
		
		DefaultTableColumnModel columnModel01
		= (DefaultTableColumnModel)tb01.getColumnModel();
		
		//列幅初期設定 表示位置設定
		TableColumn column = null;
		
		column = columnModel01.getColumn( 0);	column.setPreferredWidth( 30*A00000_Main.Mul/A00000_Main.Div);	//FG
		
		for(int i=0;i<RtMyDriverListRt.length;i++) {
			if("int".equals((String)RtMyDriverListRt[i][2])||"float".equals((String)RtMyDriverListRt[i][2])) {
				column = columnModel01.getColumn(1+(int)RtMyDriverListRt[i][1]);	column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRenderer());
			}else {
				column = columnModel01.getColumn(1+(int)RtMyDriverListRt[i][1]);	column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
			}
		}
		//スクロール用設定
		JScrollPane scpn01 = B100_FrameParts.JScrollPaneSet(10,260,1260,345,tb01);
		main_fm.add(scpn01);
		
		RenewFg=true;
		
		//検索ボタン押下時の挙動
		SearchBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int RowCount = MainFmTableModel.getRowCount();
					for(int i=0;i<RowCount;i++) {
						MainFmTableModel.removeRow(0);
					}
					
					String GetSearchMyDriverListCd				= B100_TextControl.Trim(TB_SearchMyDriverListCd.getText());
					String GetSearchMyDriverListName			= B100_TextControl.Trim(TB_SearchMyDriverListName.getText());
					String GetSearchUseWHCD						= B100_TextControl.Trim(B100_DefaultVariable.SearchWhList[1][TB_SearchUseWHCD.getSelectedIndex()]);
					String GetSearchUseShippingCompanyCd		= B100_TextControl.Trim(TB_SearchUseShippingCompanyCd.getText());
					String GetSearchUseShippingCompanyName		= B100_TextControl.Trim(TB_SearchUseShippingCompanyName.getText());
					String GetSearchUseUserCd					= B100_TextControl.Trim(TB_SearchUseUserCd.getText());
					String GetSearchUseUserName					= B100_TextControl.Trim(TB_SearchUseUserName.getText());
					
					String GetSearchMyDriverCd					= B100_TextControl.Trim(TB_SearchMyDriverCd.getText());
					String GetSearchDriverWHCD					= B100_TextControl.Trim(B100_DefaultVariable.SearchWhList[1][TB_SearchDriverWHCD.getSelectedIndex()]);
					String GetSearchDriverShippingCompanyCd		= B100_TextControl.Trim(TB_SearchDriverShippingCompanyCd.getText());
					String GetSearchDriverShippingCompanyName	= B100_TextControl.Trim(TB_SearchDriverShippingCompanyName.getText());
					String GetSearchDriverUserCd				= B100_TextControl.Trim(TB_SearchDriverUserCd.getText());
					String GetSearchDriverUserName				= B100_TextControl.Trim(TB_SearchDriverUserName.getText());
					String GetSearchDriverCallName				= B100_TextControl.Trim(TB_SearchDriverCallName.getText());
					
					String GetSearchEntryDateStr				= B100_TextControl.Trim(TB_SearchEntryDateStr.getText());
					String GetSearchEntryDateEnd				= B100_TextControl.Trim(TB_SearchEntryDateEnd.getText());
					String GetSearchUpdateDateStr				= B100_TextControl.Trim(TB_SearchUpdateDateStr.getText());
					String GetSearchUpdateDateEnd				= B100_TextControl.Trim(TB_SearchUpdateDateEnd.getText());
					String GetSearchEntryUser					= B100_TextControl.Trim(TB_SearchEntryUser.getText());
					String GetSearchUpdateUser					= B100_TextControl.Trim(TB_SearchUpdateUser.getText());
					
					Object[][] MyDriverListRt	= MyDriverListRt(
							 GetSearchMyDriverListCd
							,GetSearchMyDriverListName
							,GetSearchUseWHCD
							,GetSearchUseShippingCompanyCd
							,GetSearchUseShippingCompanyName
							,GetSearchUseUserCd
							,GetSearchUseUserName
							
							,GetSearchMyDriverCd
							,GetSearchDriverWHCD
							,GetSearchDriverShippingCompanyCd
							,GetSearchDriverShippingCompanyName
							,GetSearchDriverUserCd
							,GetSearchDriverUserName
							,GetSearchDriverCallName
							
							,GetSearchEntryDateStr
							,GetSearchEntryDateEnd
							,GetSearchUpdateDateStr
							,GetSearchUpdateDateEnd
							,GetSearchEntryUser
							,GetSearchUpdateUser
							);
					for(int i=0;i<MyDriverListRt.length;i++) {
						Object[] SetOb	= new Object[MyDriverListRt[i].length+1];
						SetOb[0]	= false;
						for(int i01=0;i01<MyDriverListRt[i].length;i01++) {
							SetOb[i01+1]	= MyDriverListRt[i][i01];
						}
						MainFmTableModel.addRow(SetOb);
					}
					if(0<MyDriverListRt.length) {
						B100_TableControl.AddSortON(tb01,MainFmTableModel);
					}else {
						B100_TableControl.AddSortOFF(tb01,MainFmTableModel);
					}
					RenewFg = true;
				}
			}
		});
		
		//条件クリアボタン押下時の挙動
		SearchCrearBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					
					TB_SearchMyDriverListCd.setText("");
					TB_SearchMyDriverListName.setText("");
					TB_SearchUseWHCD.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchWhList[1],A00000_Main.ClWh,true));
					TB_SearchUseShippingCompanyCd.setText("");
					TB_SearchUseShippingCompanyName.setText("");
					TB_SearchUseUserCd.setText("");
					TB_SearchUseUserName.setText("");
					
					TB_SearchMyDriverCd.setText("");
					TB_SearchDriverWHCD.setSelectedIndex(0);
					TB_SearchDriverShippingCompanyCd.setText("");
					TB_SearchDriverShippingCompanyName.setText("");
					TB_SearchDriverUserCd.setText("");
					TB_SearchDriverUserName.setText("");
					TB_SearchDriverCallName.setText("");
					
					TB_SearchEntryDateStr.setText("");
					TB_SearchEntryDateEnd.setText("");
					TB_SearchUpdateDateStr.setText("");
					TB_SearchUpdateDateEnd.setText("");
					TB_SearchEntryUser.setText("");
					TB_SearchUpdateUser.setText("");
					
					int RowCount = MainFmTableModel.getRowCount();
					for(int i=0;i<RowCount;i++) {
						MainFmTableModel.removeRow(0);
					}
					
					B100_TableControl.AddSortOFF(tb01,MainFmTableModel);
					
					RenewFg = true;
				}
			}
		});
		
		//チェックボックス操作時の挙動
		MainFmTableModel.addTableModelListener(new TableModelListener(){
			public void tableChanged(TableModelEvent e){
				if(RenewFg) {
					RenewFg = false;
					int row_count = tb01.getRowCount();
					Boolean setBL=Boolean.valueOf(false);
					for(int i=0;i<row_count;i++){
						if(i!=e.getFirstRow()){
							MainFmTableModel.setValueAt(setBL, i, 0);
						}else {
	
						}
					}
					RenewFg = true;
				}
			}
		});
		
		//EXITボタン押下時の挙動
		Exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				main_fm.setVisible(false);
			}
		});
		
		Object[] Rt = {
				main_fm
				,MainFmTableModel
				,tb01
				,Entry_btn
				};
		
		return Rt;
		
		
	}
	
	private static Object[][] MyDriverMstRt(String MyDriverListCd){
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
		
		if(null!=MyDriverListCd && !"".equals(B100_TextControl.Trim(MyDriverListCd))) {
			SearchMyDriverListCd.add(B100_TextControl.Trim(MyDriverListCd));
		}
		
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
			,String GetSearchMyDriverListName
			,String GetSearchUseWHCD
			,String GetSearchUseShippingCompanyCd
			,String GetSearchUseShippingCompanyName
			,String GetSearchUseUserCd
			,String GetSearchUseUserName
			
			,String GetSearchMyDriverCd
			,String GetSearchDriverWHCD
			,String GetSearchDriverShippingCompanyCd
			,String GetSearchDriverShippingCompanyName
			,String GetSearchDriverUserCd
			,String GetSearchDriverUserName
			,String GetSearchDriverCallName
			
			,String GetSearchEntryDateStr
			,String GetSearchEntryDateEnd
			,String GetSearchUpdateDateStr
			,String GetSearchUpdateDateEnd
			,String GetSearchEntryUser
			,String GetSearchUpdateUser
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
		GetSearchMyDriverListName			= B100_TextControl.Trim(GetSearchMyDriverListName);
		GetSearchUseWHCD					= B100_TextControl.Trim(GetSearchUseWHCD);
		GetSearchUseShippingCompanyCd		= B100_TextControl.Trim(GetSearchUseShippingCompanyCd);
		GetSearchUseShippingCompanyName		= B100_TextControl.Trim(GetSearchUseShippingCompanyName);
		GetSearchUseUserCd					= B100_TextControl.Trim(GetSearchUseUserCd);
		GetSearchUseUserName				= B100_TextControl.Trim(GetSearchUseUserName);
			
		GetSearchMyDriverCd					= B100_TextControl.Trim(GetSearchMyDriverCd);
		GetSearchDriverWHCD					= B100_TextControl.Trim(GetSearchDriverWHCD);
		GetSearchDriverShippingCompanyCd	= B100_TextControl.Trim(GetSearchDriverShippingCompanyCd);
		GetSearchDriverShippingCompanyName	= B100_TextControl.Trim(GetSearchDriverShippingCompanyName);
		GetSearchDriverUserCd				= B100_TextControl.Trim(GetSearchDriverUserCd);
		GetSearchDriverUserName				= B100_TextControl.Trim(GetSearchDriverUserName);
		GetSearchDriverCallName				= B100_TextControl.Trim(GetSearchDriverCallName);
			
		GetSearchEntryDateStr				= B100_TextControl.Trim(GetSearchEntryDateStr);
		GetSearchEntryDateEnd				= B100_TextControl.Trim(GetSearchEntryDateEnd);
		GetSearchUpdateDateStr				= B100_TextControl.Trim(GetSearchUpdateDateStr);
		GetSearchUpdateDateEnd				= B100_TextControl.Trim(GetSearchUpdateDateEnd);
		GetSearchEntryUser					= B100_TextControl.Trim(GetSearchEntryUser);
		GetSearchUpdateUser					= B100_TextControl.Trim(GetSearchUpdateUser);
		
		if(!"".equals(GetSearchMyDriverListCd				)){SearchMyDriverListCd.add(GetSearchMyDriverListCd);}
		if(!"".equals(GetSearchMyDriverListName				)){SearchMyDriverListName.add(GetSearchMyDriverListName);}
		if(!"".equals(GetSearchUseWHCD						)){SearchUseWHCD.add(GetSearchUseWHCD);}
		if(!"".equals(GetSearchUseShippingCompanyCd			)){SearchUseShippingCompanyCd.add(GetSearchUseShippingCompanyCd);}
		if(!"".equals(GetSearchUseShippingCompanyName		)){SearchUseShippingCompanyName.add(GetSearchUseShippingCompanyName);}
		if(!"".equals(GetSearchUseUserCd					)){SearchUseUserCd.add(GetSearchUseUserCd);}
		if(!"".equals(GetSearchUseUserName					)){SearchUseUserName.add(GetSearchUseUserName);}
			
		if(!"".equals(GetSearchMyDriverCd					)){SearchMyDriverCd.add(GetSearchMyDriverCd);}
		if(!"".equals(GetSearchDriverWHCD					)){SearchDriverWHCD.add(GetSearchDriverWHCD);}
		if(!"".equals(GetSearchDriverShippingCompanyCd		)){SearchDriverShippingCompanyCd.add(GetSearchDriverShippingCompanyCd);}
		if(!"".equals(GetSearchDriverShippingCompanyName	)){SearchDriverShippingCompanyName.add(GetSearchDriverShippingCompanyName);}
		if(!"".equals(GetSearchDriverUserCd					)){SearchDriverUserCd.add(GetSearchDriverUserCd);}
		if(!"".equals(GetSearchDriverUserName				)){SearchDriverUserName.add(GetSearchDriverUserName);}
		if(!"".equals(GetSearchDriverCallName				)){SearchDriverCallName.add(GetSearchDriverCallName);}
			
		if(!"".equals(GetSearchEntryDateStr					)){SearchEntryDateStr.add(GetSearchEntryDateStr);}
		if(!"".equals(GetSearchEntryDateEnd					)){SearchEntryDateEnd.add(GetSearchEntryDateEnd);}
		if(!"".equals(GetSearchUpdateDateStr				)){SearchUpdateDateStr.add(GetSearchUpdateDateStr);}
		if(!"".equals(GetSearchUpdateDateEnd				)){SearchUpdateDateEnd.add(GetSearchUpdateDateEnd);}
		if(!"".equals(GetSearchEntryUser					)){SearchEntryUser.add(GetSearchEntryUser);}
		if(!"".equals(GetSearchUpdateUser					)){SearchUpdateUser.add(GetSearchUpdateUser);}
		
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