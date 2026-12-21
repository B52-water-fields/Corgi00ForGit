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

public class WM100_ItemMst_00_Search{
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	
	static String[][] PrefecturesCdList;
	static String[][] MunicipalityCd;
	public static void ItemMstSearch(int x,int y) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,1300,750,"Corgi00商品マスタ検索　WM100_ItemMst_00_Search","");
		JLabel userinfo = B100_FrameParts.UserInfo();
		JButton exit_btn = B100_FrameParts.ExitBtn();
		
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		
		JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
		main_fm.add(SnapshotBtn);
		//スナップショットボタン押下時の挙動
		SnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00商品マスタ検索.png");
			}
		});
		
		//検索条件パネル
		JPanel PN_Search = B100_FrameParts.JPanelSet(10,40,1280,220,"White");
		JLabel PN_SearchLabel = B100_FrameParts.JLabelSet(10,0,150,20,"検索条件",11,0);
		
		Object[][] DefinitionRt	= M100_ItemMstRt.DefinitionRt();
		
		//検索条件
		JLabel LB_SearchClGpCd  						= B100_FrameParts.JLabelSet(		  0, 25,130,20,(String)DefinitionRt[M100_ItemMstRt.ColSearchClGpCd][5]				+":"	,11,1);
		JLabel LB_SearchItemCd  						= B100_FrameParts.JLabelSet(		  0, 50,130,20,(String)DefinitionRt[M100_ItemMstRt.ColSearchItemCd][5]				+":"	,11,1);
		JLabel LB_SearchClItemCd  						= B100_FrameParts.JLabelSet(		  0, 75,130,20,(String)DefinitionRt[M100_ItemMstRt.ColSearchClItemCd][5]				+":"	,11,1);
		JLabel LB_SearchItemName  						= B100_FrameParts.JLabelSet(		  0,100,130,20,(String)DefinitionRt[M100_ItemMstRt.ColSearchItemName][5]				+":"	,11,1);
		JLabel LB_SearchJanCd  							= B100_FrameParts.JLabelSet(		  0,125,130,20,(String)DefinitionRt[M100_ItemMstRt.ColSearchJanCd][5]					+":"	,11,1);
		JLabel LB_SearchDelFg  							= B100_FrameParts.JLabelSet(		  0,150,130,20,(String)DefinitionRt[M100_ItemMstRt.ColSearchDelFg][5]					+":"	,11,1);
		
		JLabel LB_SearchDeliveryTypeCd01  				= B100_FrameParts.JLabelSet(		310, 25,130,20,(String)DefinitionRt[M100_ItemMstRt.ColSearchDeliveryTypeCd01][5]	+":"	,11,1);
		JLabel LB_SearchDeliveryTypeCd02  				= B100_FrameParts.JLabelSet(		310, 50,130,20,(String)DefinitionRt[M100_ItemMstRt.ColSearchDeliveryTypeCd02][5]	+":"	,11,1);
		JLabel LB_SearchDeliveryTypeCd03  				= B100_FrameParts.JLabelSet(		310, 75,130,20,(String)DefinitionRt[M100_ItemMstRt.ColSearchDeliveryTypeCd03][5]	+":"	,11,1);
		JLabel LB_SearchDeliveryTypeCd04  				= B100_FrameParts.JLabelSet(		310,100,130,20,(String)DefinitionRt[M100_ItemMstRt.ColSearchDeliveryTypeCd04][5]	+":"	,11,1);
		JLabel LB_SearchDeliveryTypeCd05  				= B100_FrameParts.JLabelSet(		310,125,130,20,(String)DefinitionRt[M100_ItemMstRt.ColSearchDeliveryTypeCd05][5]	+":"	,11,1);
		JLabel LB_SearchTildFG  						= B100_FrameParts.JLabelSet(		310,150,130,20,(String)DefinitionRt[M100_ItemMstRt.ColSearchTildFG][5]				+":"	,11,1);
		JLabel LB_SearchTildName  						= B100_FrameParts.JLabelSet(		310,175,130,20,(String)DefinitionRt[M100_ItemMstRt.ColSearchTildName][5]				+":"	,11,1);
		
		JLabel LB_SearchItemMDNo  						= B100_FrameParts.JLabelSet(		620, 25,130,20,(String)DefinitionRt[M100_ItemMstRt.ColSearchItemMDNo][5]				+":"	,11,1);
		JLabel LB_SearchCategoryCd  					= B100_FrameParts.JLabelSet(		620, 50,130,20,(String)DefinitionRt[M100_ItemMstRt.ColSearchCategoryCd][5]			+":"	,11,1);
		JLabel LB_SearchCategoryName 	 				= B100_FrameParts.JLabelSet(		620, 75,130,20,(String)DefinitionRt[M100_ItemMstRt.ColSearchCategoryName][5]			+":"	,11,1);
		JLabel LB_SearchItemColorCd  					= B100_FrameParts.JLabelSet(		620,100,130,20,(String)DefinitionRt[M100_ItemMstRt.ColSearchItemColorCd][5]			+":"	,11,1);
		JLabel LB_SearchItemColorName  					= B100_FrameParts.JLabelSet(		620,125,130,20,(String)DefinitionRt[M100_ItemMstRt.ColSearchItemColorName][5]		+":"	,11,1);
		JLabel LB_SearchItemSizeCd  					= B100_FrameParts.JLabelSet(		620,150,130,20,(String)DefinitionRt[M100_ItemMstRt.ColSearchItemSizeCd][5]			+":"	,11,1);
		JLabel LB_SearchItemSizeName  					= B100_FrameParts.JLabelSet(		620,175,130,20,(String)DefinitionRt[M100_ItemMstRt.ColSearchItemSizeName][5]			+":"	,11,1);
		
		
		final JComboBox   TB_SearchClGpCd				= B100_FrameParts.JComboBoxSet(	130, 25,180,20,B100_DefaultVariable.SearchClGpList[0],11);	//荷主グループコード
		final JTextField TB_SearchItemCd  				= B100_FrameParts.JTextFieldSet(	130, 50,100,20,""						,11,0);	//商品コード
		final JTextField TB_SearchClItemCd  			= B100_FrameParts.JTextFieldSet(	130, 75,100,20,""						,11,0);	//荷主商品コード
		final JTextField TB_SearchItemName  			= B100_FrameParts.JTextFieldSet(	130,100,100,20,""						,11,0);	//商品名
		final JTextField TB_SearchJanCd  				= B100_FrameParts.JTextFieldSet(	130,125,100,20,""						,11,0);	//JANCD
		final JComboBox   TB_SearchDelFg				= B100_FrameParts.JComboBoxSet(	130,150,180,20,B100_DefaultVariable.SearchDelList[0],11);	//削除区分
		
		final JComboBox   TB_SearchDeliveryTypeCd01  	= B100_FrameParts.JComboBoxSet(	440, 25,180,20,B100_DefaultVariable.SearchDeliveryType01[0],11);	//運送タイプコード01
		final JComboBox   TB_SearchDeliveryTypeCd02  	= B100_FrameParts.JComboBoxSet(	440, 50,180,20,B100_DefaultVariable.SearchDeliveryType02[0],11);	//運送タイプコード02
		final JComboBox   TB_SearchDeliveryTypeCd03  	= B100_FrameParts.JComboBoxSet(	440, 75,180,20,B100_DefaultVariable.SearchDeliveryType03[0],11);	//運送タイプコード03
		final JComboBox   TB_SearchDeliveryTypeCd04  	= B100_FrameParts.JComboBoxSet(	440,100,180,20,B100_DefaultVariable.SearchDeliveryType04[0],11);	//運送タイプコード04
		final JComboBox   TB_SearchDeliveryTypeCd05  	= B100_FrameParts.JComboBoxSet(	440,125,180,20,B100_DefaultVariable.SearchDeliveryType05[0],11);	//運送タイプコード05
		final JComboBox   TB_SearchTildFG				= B100_FrameParts.JComboBoxSet(	440,150,180,20,B100_DefaultVariable.SearchTildFG[0],11);				//温度区分
		final JTextField TB_SearchTildName  			= B100_FrameParts.JTextFieldSet(	440,175,100,20,""						,11,0);	//温度区分名
		
		final JTextField TB_SearchItemMDNo  			= B100_FrameParts.JTextFieldSet(	750, 25,100,20,""						,11,0);	//商品モデル番号（型番）
		final JTextField TB_SearchCategoryCd  			= B100_FrameParts.JTextFieldSet(	750, 50,100,20,""						,11,0);	//商品カテゴリCD
		final JTextField TB_SearchCategoryName 	 		= B100_FrameParts.JTextFieldSet(	750, 75,100,20,""						,11,0);	//商品カテゴリ名
		final JTextField TB_SearchItemColorCd  			= B100_FrameParts.JTextFieldSet(	750,100,100,20,""						,11,0);	//商品カラーコード
		final JTextField TB_SearchItemColorName  		= B100_FrameParts.JTextFieldSet(	750,125,100,20,""						,11,0);	//商品カラー名
		final JTextField TB_SearchItemSizeCd  			= B100_FrameParts.JTextFieldSet(	750,150,100,20,""						,11,0);	//商品サイズコード
		final JTextField TB_SearchItemSizeName  		= B100_FrameParts.JTextFieldSet( 750,175,100,20,""						,11,0);	//商品サイズ名
		
		
		JLabel LB2_SearchItemCd  						= B100_FrameParts.JLabelSet(		230, 50, 80,20,B100_DefaultVariable.SearchExact					,11,0);	//商品コード
		JLabel LB2_SearchClItemCd  						= B100_FrameParts.JLabelSet(		230, 75, 80,20,B100_DefaultVariable.SearchExact					,11,0);	//荷主商品コード
		JLabel LB2_SearchItemName  						= B100_FrameParts.JLabelSet(		230,100, 80,20,B100_DefaultVariable.SearchPartial					,11,0);	//商品名
		JLabel LB2_SearchJanCd  						= B100_FrameParts.JLabelSet(		230,125, 80,20,B100_DefaultVariable.SearchExact					,11,0);	//JANCD
		
		JLabel LB2_SearchTildName  						= B100_FrameParts.JLabelSet(		540,175, 80,20,B100_DefaultVariable.SearchPartial					,11,0);	//温度区分名
		
		JLabel LB2_SearchItemMDNo  						= B100_FrameParts.JLabelSet(		850, 25, 80,20,B100_DefaultVariable.SearchExact					,11,0);	//商品モデル番号（型番）
		JLabel LB2_SearchCategoryCd  					= B100_FrameParts.JLabelSet(		850, 50, 80,20,B100_DefaultVariable.SearchExact					,11,0);	//商品カテゴリCD
		JLabel LB2_SearchCategoryName 	 				= B100_FrameParts.JLabelSet(		850, 75, 80,20,B100_DefaultVariable.SearchPartial					,11,0);	//商品カテゴリ名
		JLabel LB2_SearchItemColorCd  					= B100_FrameParts.JLabelSet(		850,100, 80,20,B100_DefaultVariable.SearchExact					,11,0);	//商品カラーコード
		JLabel LB2_SearchItemColorName  				= B100_FrameParts.JLabelSet(		850,125, 80,20,B100_DefaultVariable.SearchPartial					,11,0);	//商品カラー名
		JLabel LB2_SearchItemSizeCd  					= B100_FrameParts.JLabelSet(		850,150, 80,20,B100_DefaultVariable.SearchExact					,11,0);	//商品サイズコード
		JLabel LB2_SearchItemSizeName  					= B100_FrameParts.JLabelSet(	    850,175, 80,20,B100_DefaultVariable.SearchPartial					,11,0);	//商品サイズ名
		
		
		for(int i=0;i<B100_DefaultVariable.SearchClGpList[1].length;i++) {
			if(A00000_Main.ClGp.equals(B100_DefaultVariable.SearchClGpList[1][i])) {
				TB_SearchClGpCd.setSelectedIndex(i);
			}
		}
		
		if("9".equals(A00000_Main.LoginUserAuthorityFG)) {
			//管理者以外は荷主グループコード変更禁止
		}else {
			TB_SearchClGpCd.setEnabled(RenewFg);
		}
		
		PN_Search.add(PN_SearchLabel);
		PN_Search.add(LB_SearchClGpCd);
		PN_Search.add(TB_SearchClGpCd);
		PN_Search.add(LB_SearchItemCd);
		PN_Search.add(TB_SearchItemCd);
		PN_Search.add(LB2_SearchItemCd);
		PN_Search.add(LB_SearchClItemCd);
		PN_Search.add(TB_SearchClItemCd);
		PN_Search.add(LB2_SearchClItemCd);
		PN_Search.add(LB_SearchItemName);
		PN_Search.add(TB_SearchItemName);
		PN_Search.add(LB2_SearchItemName);
		PN_Search.add(LB_SearchDeliveryTypeCd01);
		PN_Search.add(TB_SearchDeliveryTypeCd01);
		PN_Search.add(LB_SearchDeliveryTypeCd02);
		PN_Search.add(TB_SearchDeliveryTypeCd02);
		PN_Search.add(LB_SearchDeliveryTypeCd03);
		PN_Search.add(TB_SearchDeliveryTypeCd03);
		PN_Search.add(LB_SearchDeliveryTypeCd04);
		PN_Search.add(TB_SearchDeliveryTypeCd04);
		PN_Search.add(LB_SearchDeliveryTypeCd05);
		PN_Search.add(TB_SearchDeliveryTypeCd05);
		PN_Search.add(LB_SearchTildFG);
		PN_Search.add(TB_SearchTildFG);
		PN_Search.add(LB_SearchTildName);
		PN_Search.add(TB_SearchTildName);
		PN_Search.add(LB2_SearchTildName);
		PN_Search.add(LB_SearchItemMDNo);
		PN_Search.add(TB_SearchItemMDNo);
		PN_Search.add(LB2_SearchItemMDNo);
		PN_Search.add(LB_SearchCategoryCd);
		PN_Search.add(TB_SearchCategoryCd);
		PN_Search.add(LB2_SearchCategoryCd);
		PN_Search.add(LB_SearchCategoryName);
		PN_Search.add(TB_SearchCategoryName);
		PN_Search.add(LB2_SearchCategoryName);
		PN_Search.add(LB_SearchItemColorCd);
		PN_Search.add(TB_SearchItemColorCd);
		PN_Search.add(LB2_SearchItemColorCd);
		PN_Search.add(LB_SearchItemColorName);
		PN_Search.add(TB_SearchItemColorName);
		PN_Search.add(LB2_SearchItemColorName);
		PN_Search.add(LB_SearchItemSizeCd);
		PN_Search.add(TB_SearchItemSizeCd);
		PN_Search.add(LB2_SearchItemSizeCd);
		PN_Search.add(LB_SearchItemSizeName);
		PN_Search.add(TB_SearchItemSizeName);
		PN_Search.add(LB2_SearchItemSizeName);
		PN_Search.add(LB_SearchJanCd);
		PN_Search.add(TB_SearchJanCd);
		PN_Search.add(LB2_SearchJanCd);
		PN_Search.add(LB_SearchDelFg);
		PN_Search.add(TB_SearchDelFg);
		
		//検索ボタン
		JButton SearchBtn = B100_FrameParts.BtnSet(1050,175,100,20,"検索",11);
		PN_Search.add(SearchBtn);
		
		main_fm.add(PN_Search);
		
		Object[][] RtSettingItemMstRt = M100_ItemMstRt.RtItemMstRt();
		
		String[] columnNames01 = new String[RtSettingItemMstRt.length+1];
		
		columnNames01[0] = "Fg";
		for(int i=0;i<RtSettingItemMstRt.length;i++) {
			columnNames01[1+(int)RtSettingItemMstRt[i][1]] = ""+RtSettingItemMstRt[i][3];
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
		
		for(int i=0;i<RtSettingItemMstRt.length;i++) {
			if("int".equals((String)RtSettingItemMstRt[i][2])||"float".equals((String)RtSettingItemMstRt[i][2])) {
				column = columnModel01.getColumn(1+(int)RtSettingItemMstRt[i][1]);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRenderer());
			}else {
				column = columnModel01.getColumn(1+(int)RtSettingItemMstRt[i][1]);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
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
					
					String GetSearchClGpCd = B100_DefaultVariable.SearchClGpList[1][TB_SearchClGpCd.getSelectedIndex()];	//荷主グループコード
					String GetSearchItemCd = TB_SearchItemCd.getText();		//商品コード
					String GetSearchClItemCd = TB_SearchClItemCd.getText();	//荷主商品コード
					String GetSearchItemName = TB_SearchItemName.getText();	//商品名
					String GetSearchJanCd = TB_SearchJanCd.getText();		//JANCD
					String GetSearchDelFg = B100_DefaultVariable.SearchDelList[1][TB_SearchDelFg.getSelectedIndex()];		//削除区分
					String GetSearchDeliveryTypeCd01 = B100_DefaultVariable.SearchDeliveryType01[1][TB_SearchDeliveryTypeCd01.getSelectedIndex()];	//運送タイプコード01
					String GetSearchDeliveryTypeCd02 = B100_DefaultVariable.SearchDeliveryType02[1][TB_SearchDeliveryTypeCd02.getSelectedIndex()];	//運送タイプコード02
					String GetSearchDeliveryTypeCd03 = B100_DefaultVariable.SearchDeliveryType03[1][TB_SearchDeliveryTypeCd03.getSelectedIndex()];	//運送タイプコード03
					String GetSearchDeliveryTypeCd04 = B100_DefaultVariable.SearchDeliveryType04[1][TB_SearchDeliveryTypeCd04.getSelectedIndex()];	//運送タイプコード04
					String GetSearchDeliveryTypeCd05 = B100_DefaultVariable.SearchDeliveryType05[1][TB_SearchDeliveryTypeCd05.getSelectedIndex()];	//運送タイプコード05
					String GetSearchTildFG = B100_DefaultVariable.SearchTildFG[1][TB_SearchTildFG.getSelectedIndex()];		//温度区分
					String GetSearchTildName = TB_SearchTildName.getText();				//温度区分名
					String GetSearchItemMDNo = TB_SearchItemMDNo.getText();				//商品モデル番号（型番）
					String GetSearchCategoryCd = TB_SearchCategoryCd.getText();			//商品カテゴリCD
					String GetSearchCategoryName = TB_SearchCategoryName.getText();		//商品カテゴリ名
					String GetSearchItemColorCd = TB_SearchItemColorCd.getText();		//商品カラーコード
					String GetSearchItemColorName = TB_SearchItemColorName.getText();	//商品カラー名
					String GetSearchItemSizeCd = TB_SearchItemSizeCd.getText();			//商品サイズコード
					String GetSearchItemSizeName = TB_SearchItemSizeName.getText();		//商品サイズ名
					
					if(null==GetSearchClGpCd			) {GetSearchClGpCd= "";}			//荷主グループコード
					if(null==GetSearchItemCd			) {GetSearchItemCd= "";}			//商品コード
					if(null==GetSearchClItemCd			) {GetSearchClItemCd= "";}			//荷主商品コード
					if(null==GetSearchItemName			) {GetSearchItemName= "";}			//商品名
					if(null==GetSearchJanCd				) {GetSearchJanCd= "";}				//JANCD
					if(null==GetSearchDelFg				) {GetSearchDelFg= "";}				//削除区分
					if(null==GetSearchDeliveryTypeCd01	) {GetSearchDeliveryTypeCd01= "";}	//運送タイプコード01
					if(null==GetSearchDeliveryTypeCd02	) {GetSearchDeliveryTypeCd02= "";}	//運送タイプコード02
					if(null==GetSearchDeliveryTypeCd03	) {GetSearchDeliveryTypeCd03= "";}	//運送タイプコード03
					if(null==GetSearchDeliveryTypeCd04	) {GetSearchDeliveryTypeCd04= "";}	//運送タイプコード04
					if(null==GetSearchDeliveryTypeCd05	) {GetSearchDeliveryTypeCd05= "";}	//運送タイプコード05
					if(null==GetSearchTildFG			) {GetSearchTildFG= "";}			//温度区分
					if(null==GetSearchTildName			) {GetSearchTildName= "";}			//温度区分名
					if(null==GetSearchItemMDNo			) {GetSearchItemMDNo= "";}			//商品モデル番号（型番）
					if(null==GetSearchCategoryCd		) {GetSearchCategoryCd= "";}		//商品カテゴリCD
					if(null==GetSearchCategoryName		) {GetSearchCategoryName= "";}		//商品カテゴリ名
					if(null==GetSearchItemColorCd		) {GetSearchItemColorCd= "";}		//商品カラーコード
					if(null==GetSearchItemColorName		) {GetSearchItemColorName= "";}		//商品カラー名
					if(null==GetSearchItemSizeCd		) {GetSearchItemSizeCd= "";}		//商品サイズコード
					if(null==GetSearchItemSizeName		) {GetSearchItemSizeName= "";}		//商品サイズ名
					
					GetSearchClGpCd				= B100_TextControl.Trim(GetSearchClGpCd);			//荷主グループコード
					GetSearchItemCd				= B100_TextControl.Trim(GetSearchItemCd);			//商品コード
					GetSearchClItemCd			= B100_TextControl.Trim(GetSearchClItemCd);			//荷主商品コード
					GetSearchItemName			= B100_TextControl.Trim(GetSearchItemName);			//商品名
					GetSearchJanCd				= B100_TextControl.Trim(GetSearchJanCd);			//JANCD
					GetSearchDelFg				= B100_TextControl.Trim(GetSearchDelFg);			//削除区分
					GetSearchDeliveryTypeCd01	= B100_TextControl.Trim(GetSearchDeliveryTypeCd01);	//運送タイプコード01
					GetSearchDeliveryTypeCd02	= B100_TextControl.Trim(GetSearchDeliveryTypeCd02);	//運送タイプコード02
					GetSearchDeliveryTypeCd03	= B100_TextControl.Trim(GetSearchDeliveryTypeCd03);	//運送タイプコード03
					GetSearchDeliveryTypeCd04	= B100_TextControl.Trim(GetSearchDeliveryTypeCd04);	//運送タイプコード04
					GetSearchDeliveryTypeCd05	= B100_TextControl.Trim(GetSearchDeliveryTypeCd05);	//運送タイプコード05
					GetSearchTildFG				= B100_TextControl.Trim(GetSearchTildFG);			//温度区分
					GetSearchTildName			= B100_TextControl.Trim(GetSearchTildName);			//温度区分名
					GetSearchItemMDNo			= B100_TextControl.Trim(GetSearchItemMDNo);			//商品モデル番号（型番）
					GetSearchCategoryCd			= B100_TextControl.Trim(GetSearchCategoryCd);		//商品カテゴリCD
					GetSearchCategoryName		= B100_TextControl.Trim(GetSearchCategoryName);		//商品カテゴリ名
					GetSearchItemColorCd		= B100_TextControl.Trim(GetSearchItemColorCd);		//商品カラーコード
					GetSearchItemColorName		= B100_TextControl.Trim(GetSearchItemColorName);	//商品カラー名
					GetSearchItemSizeCd			= B100_TextControl.Trim(GetSearchItemSizeCd);		//商品サイズコード
					GetSearchItemSizeName		= B100_TextControl.Trim(GetSearchItemSizeName);		//商品サイズ名
					
					ArrayList<String> SearchClCd				= new ArrayList<String>();	//荷主コード
					ArrayList<String> SearchClGpCd 				= new ArrayList<String>();	//荷主グループコード
					ArrayList<String> SearchItemCd 				= new ArrayList<String>();	//商品コード
					ArrayList<String> SearchClItemCd 			= new ArrayList<String>();	//荷主商品コード
					ArrayList<String> SearchItemName 			= new ArrayList<String>();	//商品名
					ArrayList<String> SearchDeliveryTypeCd01 	= new ArrayList<String>();	//運送タイプコード01
					ArrayList<String> SearchDeliveryTypeCd02 	= new ArrayList<String>();	//運送タイプコード02
					ArrayList<String> SearchDeliveryTypeCd03 	= new ArrayList<String>();	//運送タイプコード03
					ArrayList<String> SearchDeliveryTypeCd04 	= new ArrayList<String>();	//運送タイプコード04
					ArrayList<String> SearchDeliveryTypeCd05 	= new ArrayList<String>();	//運送タイプコード05
					ArrayList<String> SearchItemMDNo 			= new ArrayList<String>();	//商品モデル番号（型番）
					ArrayList<String> SearchCategoryCd 			= new ArrayList<String>();	//商品カテゴリCD
					ArrayList<String> SearchCategoryName 		= new ArrayList<String>();	//商品カテゴリ名
					ArrayList<String> SearchItemColorCd 		= new ArrayList<String>();	//商品カラーコード
					ArrayList<String> SearchItemColorName 		= new ArrayList<String>();	//商品カラー名
					ArrayList<String> SearchItemSizeCd 			= new ArrayList<String>();	//商品サイズコード
					ArrayList<String> SearchItemSizeName 		= new ArrayList<String>();	//商品サイズ名
					ArrayList<String> SearchJanCd 				= new ArrayList<String>();	//JANCD
					ArrayList<String> SearchTildFG 				= new ArrayList<String>();	//温度区分
					ArrayList<String> SearchTildName 			= new ArrayList<String>();	//温度区分名
					ArrayList<String> SearchDelFg 				= new ArrayList<String>();	//削除フラグ
					boolean AllSearch = true;
					
					if(!"".equals(GetSearchClGpCd			)){SearchClGpCd.add(GetSearchClGpCd);}			//荷主グループコード
					if(!"".equals(GetSearchItemCd			)){SearchItemCd.add(GetSearchItemCd);}						//商品コード
					if(!"".equals(GetSearchClItemCd			)){SearchClItemCd.add(GetSearchClItemCd);}					//荷主商品コード
					if(!"".equals(GetSearchItemName			)){SearchItemName.add(GetSearchItemName);}					//商品名
					if(!"".equals(GetSearchJanCd			)){SearchJanCd.add(GetSearchJanCd);}						//JANCD
					if(!"".equals(GetSearchDelFg			)){SearchDelFg.add(GetSearchDelFg);}						//削除区分
					if(!"".equals(GetSearchDeliveryTypeCd01	)){SearchDeliveryTypeCd01.add(GetSearchDeliveryTypeCd01);}	//運送タイプコード01
					if(!"".equals(GetSearchDeliveryTypeCd02	)){SearchDeliveryTypeCd02.add(GetSearchDeliveryTypeCd02);}	//運送タイプコード02
					if(!"".equals(GetSearchDeliveryTypeCd03	)){SearchDeliveryTypeCd03.add(GetSearchDeliveryTypeCd03);}	//運送タイプコード03
					if(!"".equals(GetSearchDeliveryTypeCd04	)){SearchDeliveryTypeCd04.add(GetSearchDeliveryTypeCd04);}	//運送タイプコード04
					if(!"".equals(GetSearchDeliveryTypeCd05	)){SearchDeliveryTypeCd05.add(GetSearchDeliveryTypeCd05);}	//運送タイプコード05
					if(!"".equals(GetSearchTildFG			)){SearchTildFG.add(GetSearchTildFG);}						//温度区分
					if(!"".equals(GetSearchTildName			)){SearchTildName.add(GetSearchTildName);}					//温度区分名
					if(!"".equals(GetSearchItemMDNo			)){SearchItemMDNo.add(GetSearchItemMDNo);}					//商品モデル番号（型番）
					if(!"".equals(GetSearchCategoryCd		)){SearchCategoryCd.add(GetSearchCategoryCd);}				//商品カテゴリCD
					if(!"".equals(GetSearchCategoryName		)){SearchCategoryName.add(GetSearchCategoryName);}			//商品カテゴリ名
					if(!"".equals(GetSearchItemColorCd		)){SearchItemColorCd.add(GetSearchItemColorCd);}			//商品カラーコード
					if(!"".equals(GetSearchItemColorName	)){SearchItemColorName.add(GetSearchItemColorName);}		//商品カラー名
					if(!"".equals(GetSearchItemSizeCd		)){SearchItemSizeCd.add(GetSearchItemSizeCd);}				//商品サイズコード
					if(!"".equals(GetSearchItemSizeName		)){SearchItemSizeName.add(GetSearchItemSizeName);}			//商品サイズ名
					
					Object[][] ItemMstRt = M100_ItemMstRt.ItemMstRt(
							SearchClCd,				//荷主コード
							SearchClGpCd,			//荷主グループコード
							SearchItemCd,			//商品コード
							SearchClItemCd,			//荷主商品コード
							SearchItemName,			//商品名
							SearchDeliveryTypeCd01,	//運送タイプコード01
							SearchDeliveryTypeCd02,	//運送タイプコード02
							SearchDeliveryTypeCd03,	//運送タイプコード03
							SearchDeliveryTypeCd04,	//運送タイプコード04
							SearchDeliveryTypeCd05,	//運送タイプコード05
							SearchItemMDNo,			//商品モデル番号（型番）
							SearchCategoryCd,		//商品カテゴリCD
							SearchCategoryName,		//商品カテゴリ名
							SearchItemColorCd,		//商品カラーコード
							SearchItemColorName,	//商品カラー名
							SearchItemSizeCd,		//商品サイズコード
							SearchItemSizeName,		//商品サイズ名
							SearchJanCd,			//JANCD
							SearchTildFG,			//温度区分
							SearchTildName,			//温度区分名
							SearchDelFg,			//削除フラグ
							AllSearch);
					
					for(int i=0;i<ItemMstRt.length;i++) {
						Object[] SetOb = new Object[ItemMstRt[i].length+1];
						SetOb[0] = false;
						for(int i01=0;i01<ItemMstRt[i].length;i01++) {
							SetOb[i01+1] = ""+ItemMstRt[i][i01];
						}
						MainFmTableModel.addRow(SetOb);
					}
					if(0<ItemMstRt.length) {
						B100_TableControl.AddSortON(tb01,MainFmTableModel);
					}else {
						B100_TableControl.AddSortOFF(tb01,MainFmTableModel);
					}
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
						WM100_ItemMst_02_ExcelEntry.ItemMstExcelEntry(0,0,Selected);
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
					String TgtItemCd = "";
					
					for(int i=0;i<RowCount;i++) {
						if((boolean)MainFmTableModel.getValueAt(i, 0)) {
							TgtClgpCd 	= ""+MainFmTableModel.getValueAt(i, 1+M100_ItemMstRt.ColClGpCd);
							TgtItemCd 	= ""+MainFmTableModel.getValueAt(i, 1+M100_ItemMstRt.ColItemCd);
						}
					}
					if(!"".equals(TgtClgpCd) && !"".equals(TgtItemCd)) {
						SetX=main_fm.getX();
						SetY=main_fm.getY();
		
						main_fm.setVisible(false);
						main_fm.dispose();
						
						WM100_ItemMst_01_RenewAndCreate.ItemMstRenewAndCreate(0,0,TgtClgpCd,TgtItemCd);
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
					
					WM100_ItemMst_01_RenewAndCreate.ItemMstRenewAndCreate(0,0,"","");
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
					B100_TableControl.TableOutPutCsv("出力先選択","商品マスタ検索結果",tb01);
					RenewFg = true;
				}
			}
		});
		
		//エクセル出力ボタン押下時の挙動
		ExcelBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					B100_TableControl.TableOutPutExcel("出力先選択","商品マスタ検索結果",tb01);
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