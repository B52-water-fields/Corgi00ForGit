import java.awt.Font;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JComboBox;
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

public class WM100_LocationMst_00_Search{
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	public static void LocationMstSearch(int x,int y) {
		
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,900,750,"Corgi00ロケーションマスタ検索　WM100_LocationMst_00_Search","");
		JLabel userinfo = B100_FrameParts.UserInfo();
		JButton exit_btn = B100_FrameParts.ExitBtn();
		
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		
		JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
		main_fm.add(SnapshotBtn);
		//スナップショットボタン押下時の挙動
		SnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00ロケーションマスタ検索.png");
			}
		});
		
		//検索条件パネル
		JPanel PN_Search = B100_FrameParts.JPanelSet(			 10, 40,870,180,"White");
		JLabel PN_SearchLabel = B100_FrameParts.JLabelSet(	 10,  0,150,20,"検索条件",11,0);
		PN_Search.add(PN_SearchLabel);
		main_fm.add(PN_Search);
		
		Object[][] DefinitionRt			= M100_LocationMstRt.DefinitionRt();
		
		JLabel LB_SearchClCd		= B100_FrameParts.JLabelSet(  0, 25,100,20,(String)DefinitionRt[M100_LocationMstRt.ColSearchClCd][5]		+":"	,11,1);
		JLabel LB_SearchWhCd		= B100_FrameParts.JLabelSet(  0, 50,100,20,(String)DefinitionRt[M100_LocationMstRt.ColSearchWhCd][5]		+":"	,11,1);
		JLabel LB_SearchLoc			= B100_FrameParts.JLabelSet(  0, 75,100,20,(String)DefinitionRt[M100_LocationMstRt.ColSearchLoc][5]		+":"	,11,1);
		JLabel LB_SearchLocName		= B100_FrameParts.JLabelSet(  0,100,100,20,(String)DefinitionRt[M100_LocationMstRt.ColSearchLocName][5]	+":"	,11,1);
		JLabel LB_SearchType		= B100_FrameParts.JLabelSet(  0,125,100,20,(String)DefinitionRt[M100_LocationMstRt.ColSearchType][5]		+":"	,11,1);
		
		final JComboBox   TB_SearchClCd		= B100_FrameParts.JComboBoxSet( 100, 25,200,20,B100_DefaultVariable.SearchClList[0],11);	//荷主コード
		final JComboBox   TB_SearchWhCd		= B100_FrameParts.JComboBoxSet( 100, 50,200,20,B100_DefaultVariable.SearchWhList[0],11);	//倉庫コード
		final JTextField  TB_SearchLoc		= B100_FrameParts.JTextFieldSet(100, 75,100,20,"",11,0);										//ロケーション
		final JTextField  TB_SearchLocName	= B100_FrameParts.JTextFieldSet(100,100,100,20,"",11,0);										//ロケーション名
		final JComboBox   TB_SearchType		= B100_FrameParts.JComboBoxSet( 100,125,100,20,B100_DefaultVariable.SearchLocType[0],11);	//ロケタイプ
		
		JLabel LB2_SearchLoc		= B100_FrameParts.JLabelSet(  200, 75,100,20,B100_DefaultVariable.SearchPrefix	,11,0);
		JLabel LB2_SearchLocName	= B100_FrameParts.JLabelSet(  200,100,100,20,B100_DefaultVariable.SearchPartial	,11,0);
		
		for(int i=0;i<B100_DefaultVariable.SearchClList[1].length;i++) {
			if(A00000_Main.ClCd.equals(B100_DefaultVariable.SearchClList[1][i])) {
				TB_SearchClCd.setSelectedIndex(i);
			}
		}
		for(int i=0;i<B100_DefaultVariable.SearchWhList[1].length;i++) {
			if(A00000_Main.ClWh.equals(B100_DefaultVariable.SearchWhList[1][i])) {
				TB_SearchWhCd.setSelectedIndex(i);
			}
		}
		if("9".equals(A00000_Main.LoginUserAuthorityFG)) {
			
		}else {
			TB_SearchClCd.setEnabled(false);
			TB_SearchWhCd.setEnabled(false);
		}
		
		PN_Search.add(LB_SearchClCd);
		PN_Search.add(LB_SearchWhCd);
		PN_Search.add(LB_SearchLoc);
		PN_Search.add(LB_SearchLocName);
		PN_Search.add(LB_SearchType);
		
		PN_Search.add(TB_SearchClCd);
		PN_Search.add(TB_SearchWhCd);
		PN_Search.add(TB_SearchLoc);
		PN_Search.add(TB_SearchLocName);
		PN_Search.add(TB_SearchType);
		
		PN_Search.add(LB2_SearchLoc);
		PN_Search.add(LB2_SearchLocName);
		
		//検索ボタン
		JButton SearchBtn = B100_FrameParts.BtnSet(100,150,100,20,"検索",11);
		PN_Search.add(SearchBtn);
		
		Object[][] RtSettingLocationMstRt = M100_LocationMstRt.RtLocationMstRt();
		
		String[] columnNames01 = new String[RtSettingLocationMstRt.length+1];
		
		columnNames01[0] = "Fg";
		for(int i=0;i<RtSettingLocationMstRt.length;i++) {
			columnNames01[1+(int)RtSettingLocationMstRt[i][1]] = ""+RtSettingLocationMstRt[i][3];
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
		
		for(int i=0;i<RtSettingLocationMstRt.length;i++) {
			if("int".equals((String)RtSettingLocationMstRt[i][2])||"float".equals((String)RtSettingLocationMstRt[i][2])) {
				column = columnModel01.getColumn(1+(int)RtSettingLocationMstRt[i][1]);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRenderer());
			}else {
				column = columnModel01.getColumn(1+(int)RtSettingLocationMstRt[i][1]);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
			}
		}
		
		//スクロール用設定
		JScrollPane scpn01 = B100_FrameParts.JScrollPaneSet(10,230,870,395,tb01);
		main_fm.add(scpn01);
		
		//CSVボタン
		JButton CsvBtn = B100_FrameParts.BtnSet(			 10,660,100,20,"csv出力",11);
		main_fm.add(CsvBtn);
		
		JLabel LB_RenewBtn  = B100_FrameParts.JLabelSet(	130,640,100,20,"チェック行を" ,11,2);
		main_fm.add(LB_RenewBtn);
		
		//修正ボタン
		JButton RenewBtn = B100_FrameParts.BtnSet(			130,660,100,20,"修正",11);
		main_fm.add(RenewBtn);
		
		//新規登録ボタン
		JButton CreateBtn = B100_FrameParts.BtnSet(		250,660,100,20,"新規登録",11);
		main_fm.add(CreateBtn);
		
		//Excel出力ボタン
		JButton ExcelBtn = B100_FrameParts.BtnSet(			370,660,100,20,"Excel出力",11);
		main_fm.add(ExcelBtn);
		
		//Excel取込ボタン
		JButton ExcelEntryBtn = B100_FrameParts.BtnSet(	490,660,100,20,"Excel取込",11);
		main_fm.add(ExcelEntryBtn);	
		
		main_fm.setVisible(true);
		RenewFg = true;
		
		//検索ボタン押下時の挙動
		SearchBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int row_count = MainFmTableModel.getRowCount();
					Boolean setBL=Boolean.valueOf(false);
					for(int i=0;i<row_count;i++){
						MainFmTableModel.removeRow(0);
					}
					
					String GetSearchClCd 	= B100_DefaultVariable.SearchClList[1][TB_SearchClCd.getSelectedIndex()];
					String GetSearchWhCd 	= B100_DefaultVariable.SearchWhList[1][TB_SearchWhCd.getSelectedIndex()];
					String GetSearchLoc 	= TB_SearchLoc.getText();
					String GetSearchLocName = TB_SearchLocName.getText();
					String GetSearchType 	= B100_DefaultVariable.SearchLocType[1][TB_SearchType.getSelectedIndex()];
					
					if(null==GetSearchClCd		){GetSearchClCd 	= "";}
					if(null==GetSearchWhCd		){GetSearchWhCd 	= "";}
					if(null==GetSearchLoc		){GetSearchLoc 		= "";}
					if(null==GetSearchLocName	){GetSearchLocName 	= "";}
					if(null==GetSearchType		){GetSearchType 	= "";}
					
					GetSearchClCd 		= B100_TextControl.Trim(GetSearchClCd);
					GetSearchWhCd 		= B100_TextControl.Trim(GetSearchWhCd);
					GetSearchLoc 		= B100_TextControl.Trim(GetSearchLoc);
					GetSearchLocName 	= B100_TextControl.Trim(GetSearchLocName);
					GetSearchType 		= B100_TextControl.Trim(GetSearchType);
					
					ArrayList<String> SearchClCd 	= new ArrayList<String>();	//荷主コード
					ArrayList<String> SearchWhCd 	= new ArrayList<String>();	//倉庫コード
					ArrayList<String> SearchLoc 	= new ArrayList<String>();	//ロケーション
					ArrayList<String> SearchLocName = new ArrayList<String>();	//ロケーション名
					ArrayList<Integer> SearchType 	= new ArrayList<Integer>();	//ロケタイプ
					boolean LocExactMatch = false;	//ロケーション完全一致
					boolean AllSearch = true;
					
					if(!"".equals(GetSearchClCd		)){SearchClCd.add(		GetSearchClCd);}	//荷主コード
					if(!"".equals(GetSearchWhCd		)){SearchWhCd.add(		GetSearchWhCd);}	//倉庫コード
					if(!"".equals(GetSearchLoc		)){SearchLoc.add(		GetSearchLoc);}		//ロケーション
					if(!"".equals(GetSearchLocName	)){SearchLocName.add(	GetSearchLocName);}	//ロケーション名
					if(!"".equals(GetSearchType		)){SearchType.add(		B100_TextControl.TextToInt(GetSearchType));}	//ロケタイプ
					
					Object[][] LocationMstRt = M100_LocationMstRt.LocationMstRt(
							SearchClCd,		//荷主コード
							SearchWhCd,		//倉庫コード
							SearchLoc,		//ロケーション
							SearchLocName,	//ロケーション名
							SearchType,		//ロケタイプ
							LocExactMatch,	//ロケーション完全一致
							AllSearch);
					
					for(int i=0;i<LocationMstRt.length;i++) {
						Object[] SetOb = new Object[LocationMstRt[i].length+1];
						SetOb[0] = false;
						for(int i01=0;i01<LocationMstRt[i].length;i01++) {
							SetOb[i01+1] = ""+LocationMstRt[i][i01];
						}
						MainFmTableModel.addRow(SetOb);
					}
					if(0<LocationMstRt.length) {
						B100_TableControl.AddSortON(tb01,MainFmTableModel);
					}else {
						B100_TableControl.AddSortOFF(tb01,MainFmTableModel);
					}
					
					RenewFg = true;
				}
			}
		});
		
		//修正ボタン
		RenewBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int RowCount = MainFmTableModel.getRowCount();
					String TgtClCd 	= "";
					String TgtWhCd 	= "";
					String TgtLoc 	= "";
					boolean KickFg = false;
					for(int i=0;i<RowCount;i++) {
						if((boolean)MainFmTableModel.getValueAt(i, 0)) {
							TgtClCd = ""+MainFmTableModel.getValueAt(i, M100_LocationMstRt.ColClCd+1);
							TgtWhCd = ""+MainFmTableModel.getValueAt(i, M100_LocationMstRt.ColWhCd+1);
							TgtLoc 	= ""+MainFmTableModel.getValueAt(i, M100_LocationMstRt.ColLoc+1);
							KickFg = true;
						}
					}
					if(KickFg) {
						SetX=main_fm.getX();
						SetY=main_fm.getY();

						main_fm.setVisible(false);
						main_fm.dispose();
						WM100_LocationMst_01_RenewAndCreate.LocationMstRenewAndCreate(0,0,TgtClCd,TgtWhCd,TgtLoc);
					}
					RenewFg = true;
				}
			}
		});
				
		//新規登録ボタン
		CreateBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					SetX=main_fm.getX();
					SetY=main_fm.getY();

					main_fm.setVisible(false);
					main_fm.dispose();
					
					String TgtClCd 	= "";
					String TgtWhCd 	= "";
					String TgtLoc 	= "";
					WM100_LocationMst_01_RenewAndCreate.LocationMstRenewAndCreate(0,0,TgtClCd,TgtWhCd,TgtLoc);
					RenewFg = true;
				}
			}
		});
		
		//Excel取込ボタン押下時の挙動
		ExcelEntryBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					String MSG = "エクセルファイル選択";
					String[] file_type = {".xlsx"};
					String file_type_name = "エクセルファイル";
					String Selected = B100_FileSelect.FileSelect(MSG,file_type,file_type_name);
					
					if(null!=Selected && !Selected.equals(Selected.replace(".xlsx", ""))) {
						SetX=main_fm.getX();
						SetY=main_fm.getY();

						main_fm.setVisible(false);
						main_fm.dispose();
						WM100_LocationMst_02_ExcelEntry.LocationMstExcelEntry(0,0,Selected);
					}
					RenewFg = true;
				}
			}
		});
		
		//チェックボックス操作時の挙動
		MainFmTableModel.addTableModelListener(new TableModelListener(){
			public void tableChanged(TableModelEvent e){
				if(RenewFg) {
					RenewFg = false;
					int row_count = MainFmTableModel.getRowCount();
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
		
		//CSVボタン押下時の挙動
		CsvBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					B100_TableControl.TableOutPutCsv("出力先選択","ロケーションマスタ検索結果",tb01);
					RenewFg = true;
				}
			}
		});
		
		//エクセル出力ボタン押下時の挙動
		ExcelBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					B100_TableControl.TableOutPutExcel("出力先選択","ロケーションマスタ検索結果",tb01);
					RenewFg = true;
				}
			}
		});
		
		//EXITボタン押下時の挙動
		exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				A00001_MstMain.MstMain(0, 0);
			}
		});
	}
}