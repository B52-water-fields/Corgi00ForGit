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

public class WM100_ItemComversionMst_00_Search{
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	public static void ItemComversionMstSearch(int x,int y) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,1300,750,"Corgi00商品変換マスタ検索　WM100_ItemComversionMst_00_Search","");
		JLabel userinfo = B100_FrameParts.UserInfo();
		JButton exit_btn = B100_FrameParts.ExitBtn();
		
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		
		JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
		main_fm.add(SnapshotBtn);
		//スナップショットボタン押下時の挙動
		SnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00商品変換マスタ検索.png");
			}
		});
		
		//検索条件パネル
		JPanel PN_Search = B100_FrameParts.JPanelSet(10,40,1280,220,"White");
		JLabel PN_SearchLabel = B100_FrameParts.JLabelSet(10,0,150,20,"検索条件",11,0);
		
		Object[][] DefinitionRt			= M100_ItemComversionMstRt.DefinitionRt();
		
		//検索条件
		JLabel LB_SearchClGpCd		= B100_FrameParts.JLabelSet(	  0, 25,130,20,(String)DefinitionRt[M100_ItemComversionMstRt.ColSearchClGpCd][5]		+":"	,11,1);
		JLabel LB_SearchClCd		= B100_FrameParts.JLabelSet(	  0, 50,130,20,(String)DefinitionRt[M100_ItemComversionMstRt.ColSearchClCd][5]		+":"	,11,1);
		JLabel LB_SearchItemCd		= B100_FrameParts.JLabelSet(	  0, 75,130,20,(String)DefinitionRt[M100_ItemComversionMstRt.ColSearchItemCd][5]		+":"	,11,1);
		JLabel LB_SearchClItemCd	= B100_FrameParts.JLabelSet(	  0,100,130,20,(String)DefinitionRt[M100_ItemComversionMstRt.ColSearchClItemCd][5]	+":"	,11,1);
		JLabel LB_SearchItemName	= B100_FrameParts.JLabelSet(	  0,125,130,20,(String)DefinitionRt[M100_ItemComversionMstRt.ColSearchItemName][5]	+":"	,11,1);
		
		final JComboBox   TB_SearchClGpCd	= B100_FrameParts.JComboBoxSet(	130, 25,250,20,B100_DefaultVariable.SearchClGpList[0],11);	//荷主グループコード
		final JComboBox   TB_SearchClCd		= B100_FrameParts.JComboBoxSet(	130, 50,250,20,B100_DefaultVariable.SearchClList[0],11);		//荷主コード
		final JTextField  TB_SearchItemCd	= B100_FrameParts.JTextFieldSet(	130, 75,100,20,""	,11,0);		//商品コード
		final JTextField  TB_SearchClItemCd	= B100_FrameParts.JTextFieldSet(	130,100,100,20,""	,11,0);		//荷主商品コード
		final JTextField  TB_SearchItemName	= B100_FrameParts.JTextFieldSet(	130,125,100,20,""	,11,0);		//商品名
		
		JLabel LB2_SearchItemCd		= B100_FrameParts.JLabelSet(	230, 75, 80,20,B100_DefaultVariable.SearchExact	,11,0);
		JLabel LB2_SearchClItemCd	= B100_FrameParts.JLabelSet(	230,100, 80,20,B100_DefaultVariable.SearchExact	,11,0);
		JLabel LB2_SearchItemName	= B100_FrameParts.JLabelSet(	230,125, 80,20,B100_DefaultVariable.SearchPartial	,11,0);
		
		//荷主グループ検索条件に現在荷主を設定 管理者以外は荷主選択条件固定する
		for(int i=0;i<B100_DefaultVariable.SearchClGpList[1].length;i++) {
			if(A00000_Main.ClGp.equals(""+B100_DefaultVariable.SearchClGpList[1][i])) {
				TB_SearchClGpCd.setSelectedIndex(i);
			}
		}
		for(int i=0;i<B100_DefaultVariable.SearchClList[1].length;i++) {
			if(A00000_Main.ClCd.equals(""+B100_DefaultVariable.SearchClList[1][i])) {
				TB_SearchClCd.setSelectedIndex(i);
			}
		}
		if("9".equals(A00000_Main.LoginUserAuthorityFG)) {
			
		}else {
			TB_SearchClGpCd.setEditable(false);
			TB_SearchClCd.setEditable(false);
		}
		
		PN_Search.add(LB_SearchClGpCd);
		PN_Search.add(LB_SearchClCd);
		PN_Search.add(LB_SearchItemCd);
		PN_Search.add(LB_SearchClItemCd);
		PN_Search.add(LB_SearchItemName);
		
		PN_Search.add(TB_SearchClGpCd);
		PN_Search.add(TB_SearchClCd);
		PN_Search.add(TB_SearchItemCd);
		PN_Search.add(TB_SearchClItemCd);
		PN_Search.add(TB_SearchItemName);
		
		PN_Search.add(LB2_SearchItemCd);
		PN_Search.add(LB2_SearchClItemCd);
		PN_Search.add(LB2_SearchItemName);
		
		//検索ボタン
		JButton SearchBtn = B100_FrameParts.BtnSet(130,175,100,20,"検索",11);
		PN_Search.add(SearchBtn);
		
		main_fm.add(PN_Search);
		
		//検索結果
		Object[][] RtItemComversionMstRt = M100_ItemComversionMstRt.RtItemComversionMstRt();
		
		String[] columnNames01 = new String[RtItemComversionMstRt.length+1];
		
		columnNames01[0] = "Fg";
		for(int i=0;i<RtItemComversionMstRt.length;i++) {
			columnNames01[1+(int)RtItemComversionMstRt[i][1]] = ""+RtItemComversionMstRt[i][3];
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
		
		for(int i=0;i<RtItemComversionMstRt.length;i++) {
			if("int".equals((String)RtItemComversionMstRt[i][2])||"float".equals((String)RtItemComversionMstRt[i][2])) {
				column = columnModel01.getColumn(1+(int)RtItemComversionMstRt[i][1]);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRenderer());
			}else {
				column = columnModel01.getColumn(1+(int)RtItemComversionMstRt[i][1]);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
			}
		}
		
		//スクロール用設定
		JScrollPane scpn01 = B100_FrameParts.JScrollPaneSet(10,270,1280,350,tb01);
		main_fm.add(scpn01);
		
		//CSVボタン
		JButton CsvBtn = B100_FrameParts.BtnSet(			 10,660,100,20,"csv出力",11);
		main_fm.add(CsvBtn);
		
		JLabel LB_RenewBtn  = B100_FrameParts.JLabelSet(	130,640,100,20,"チェック行を" ,11,2);
		main_fm.add(LB_RenewBtn);
		
		//修正ボタン
		JButton RenewBtn = B100_FrameParts.BtnSet(		130,660,100,20,"修正",11);
		main_fm.add(RenewBtn);
		
		//新規登録ボタン
		JButton CreateBtn = B100_FrameParts.BtnSet(		250,660,100,20,"新規登録",11);
		main_fm.add(CreateBtn);
		
		//Excel出力ボタン
		JButton ExcelBtn = B100_FrameParts.BtnSet(		370,660,100,20,"Excel出力",11);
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
					
					int RowCount = MainFmTableModel.getRowCount();
					for(int i=0;i<RowCount;i++) {
						MainFmTableModel.removeRow(0);
					}
					String GetSearchClGpCd 		= B100_DefaultVariable.SearchClGpList[1][TB_SearchClGpCd.getSelectedIndex()];	//荷主グループコード
					String GetSearchClCd 		= B100_DefaultVariable.SearchClList[1][TB_SearchClCd.getSelectedIndex()];		//荷主コード
					String GetSearchItemCd		= TB_SearchItemCd.getText();	//商品コード
					String GetSearchClItemCd	= TB_SearchClItemCd.getText();	//荷主商品コード
					String GetSearchItemName	= TB_SearchItemName.getText();	//商品名
					
					if(null==GetSearchClGpCd	){GetSearchClGpCd="";}		//荷主グループコード
					if(null==GetSearchClCd		){GetSearchClCd="";}		//荷主コード
					if(null==GetSearchItemCd	){GetSearchItemCd="";}		//商品コード
					if(null==GetSearchClItemCd	){GetSearchClItemCd="";}	//荷主商品コード
					if(null==GetSearchItemName	){GetSearchClItemCd="";}	//商品名
					
					GetSearchClGpCd		= B100_TextControl.Trim(GetSearchClGpCd);		//荷主グループコード
					GetSearchClCd		= B100_TextControl.Trim(GetSearchClCd);		//荷主コード
					GetSearchItemCd		= B100_TextControl.Trim(GetSearchItemCd);		//商品コード
					GetSearchClItemCd	= B100_TextControl.Trim(GetSearchClItemCd);	//荷主商品コード
					GetSearchItemName	= B100_TextControl.Trim(GetSearchClItemCd);	//商品名
					
					ArrayList<String> SearchClGpCd = new ArrayList<String>();		//荷主グループコード
					ArrayList<String> SearchClCd = new ArrayList<String>();			//荷主コード
					ArrayList<String> SearchItemCd = new ArrayList<String>();		//商品コード
					ArrayList<String> SearchClItemCd = new ArrayList<String>();		//荷主商品コード
					ArrayList<String> SearchItemName = new ArrayList<String>();		//商品名
					boolean AllSearch = true;
					
					if(!"".equals(GetSearchClGpCd	)){SearchClGpCd.add(GetSearchClGpCd);}		//荷主グループコード
					if(!"".equals(GetSearchClCd		)){SearchClCd.add(GetSearchClCd);}			//荷主コード
					if(!"".equals(GetSearchItemCd	)){SearchItemCd.add(GetSearchItemCd);}		//商品コード
					if(!"".equals(GetSearchClItemCd	)){SearchClItemCd.add(GetSearchClItemCd);}	//荷主商品コード
					if(!"".equals(GetSearchItemName	)){SearchItemName.add(GetSearchClItemCd);}	//商品名
					
					Object[][] ItemComversionMstRt = M100_ItemComversionMstRt.ItemComversionMstRt(
							SearchClGpCd,			//荷主グループコード
							SearchClCd,				//荷主コード
							SearchItemCd,			//商品コード
							SearchClItemCd,			//荷主商品コード
							SearchItemName,			//商品名
							AllSearch);
					
					for(int i=0;i<ItemComversionMstRt.length;i++) {
						Object[] SetOb = new Object[ItemComversionMstRt[i].length+1];
						SetOb[0] = false;
						for(int i01=0;i01<ItemComversionMstRt[i].length;i01++) {
							SetOb[i01+1] = ""+ItemComversionMstRt[i][i01];
						}
						MainFmTableModel.addRow(SetOb);
					}
					if(0<ItemComversionMstRt.length) {
						B100_TableControl.AddSortON(tb01,MainFmTableModel);
					}else {
						B100_TableControl.AddSortOFF(tb01,MainFmTableModel);
					}
					
					RenewFg = true;
				}
			}
		});
		//修正ボタン押下時の挙動
		RenewBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int RowCount = MainFmTableModel.getRowCount();
					String TgtClgpCd = "";
					String TgtClCd = "";
					String TgtClItemCd = "";
					
					for(int i=0;i<RowCount;i++) {
						if((boolean)MainFmTableModel.getValueAt(i, 0)) {
							TgtClgpCd 		= ""+MainFmTableModel.getValueAt(i,1+M100_ItemComversionMstRt.ColClGpCd);
							TgtClCd			= ""+MainFmTableModel.getValueAt(i,1+M100_ItemComversionMstRt.ColClCd);
							TgtClItemCd 	= ""+MainFmTableModel.getValueAt(i,1+M100_ItemComversionMstRt.ColClItemCd);
						}
					}
					if(!"".equals(TgtClgpCd) && !"".equals(TgtClCd) && !"".equals(TgtClItemCd)) {
						SetX=main_fm.getX();
						SetY=main_fm.getY();
		
						main_fm.setVisible(false);
						main_fm.dispose();
						
						WM100_ItemComversionMst_01_RenewAndCreate.ItemComversionMstRenewAndCreate(0,0,TgtClgpCd,TgtClCd,TgtClItemCd);
					}
					RenewFg = true;
				}
			}
		});
		
		//新規登録ボタン押下時の挙動
		CreateBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					SetX=main_fm.getX();
					SetY=main_fm.getY();
	
					main_fm.setVisible(false);
					main_fm.dispose();
					
					WM100_ItemComversionMst_01_RenewAndCreate.ItemComversionMstRenewAndCreate(0,0,"","","");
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
		
		//CSVボタン押下時の挙動
		CsvBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					B100_TableControl.TableOutPutCsv("出力先選択","商品変換マスタ検索結果",tb01);
					RenewFg = true;
				}
			}
		});
		
		//エクセル出力ボタン押下時の挙動
		ExcelBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					B100_TableControl.TableOutPutExcel("出力先選択","商品変換マスタ検索結果",tb01);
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
						WM100_ItemComversionMst_02_ExcelEntry.ItemComversionMstExcelEntry(0,0,Selected);
					}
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