import java.awt.Desktop;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

public class WT100_Okuridata_11_AnySomeEntrySourceDataView{
	
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	
	
	static final int ColClWh			=  0;	//出荷倉庫
	static final int ColClCd			=  1;	//荷主
	static final int ColPlanDate		=  2;	//出荷予定日
	static final int ColClDeliNo		=  3;	//荷主予定番号
	static final int ColDeName			=  4;	//届先名
	static final int ColDePost			=  5;	//届先郵便
	static final int ColDeAdd01		=  6;	//届先住所01
	static final int ColDeAdd02		=  7;	//届先住所02
	static final int ColDeTel			=  8;	//届先TEL
	static final int ColClItemCd		=  9;	//荷主商品コード
	static final int Collot			= 10;	//ロット
	static final int ColExpDate		= 11;	//消費期限
	static final int ColPlanQty		= 12;	//予定数量
	static final int ColHdCom			= 13;	//ヘッダコメント
	static final int ColMsCom			= 14;	//明細コメント
	
	
	public static Object[][] RtOkuridataAnySomeEntrySourceDataView() {
		Object[][] Rt	= {
				 {"ClWh"		,ColClWh			,"String"		,"出荷倉庫"			,"Key"	}
				,{"ClCd"		,ColClCd			,"String"		,"荷主"				,"Key"	}
				,{"PlanDate"	,ColPlanDate		,"Date"			,"出荷予定日"		,"Key"	}
				,{"ClDeliNo"	,ColClDeliNo		,"String"		,"荷主予定番号"		,"Key"	}
				,{"DeName"		,ColDeName			,"String"		,"届先名"			,"Key"	}
				,{"DePost"		,ColDePost			,"String"		,"届先郵便"			,"Key"	}
				,{"DeAdd01"		,ColDeAdd01		,"String"		,"届先住所01"		,"Key"	}
				,{"DeAdd02"		,ColDeAdd02		,"String"		,"届先住所02"		,"Key"	}
				,{"DeTel"		,ColDeTel			,"String"		,"届先TEL"			,"Key"	}
				,{"ClItemCd"	,ColClItemCd		,"String"		,"荷主商品コード"	,""		}
				,{"lot"			,Collot			,"String"		,"ロット"			,""		}
				,{"ExpDate"		,ColExpDate		,"Date"			,"消費期限"			,""		}
				,{"PlanQty"		,ColPlanQty		,"int"			,"予定数量"			,""		}
				,{"HdCom"		,ColHdCom			,"String"		,"ヘッダコメント"	,""		}
				,{"MsCom"		,ColMsCom			,"String"		,"明細コメント"		,""		}
				};
		Rt = B100_LanguageControl.RtControl(Rt);
		return Rt;
	}
	
	public static void OkuridataAnySomeEntrySourceDataView(int x,int y,String[][] EntryData) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,900,750,"Corgi00出荷予定一括登録（任意届先 データ内容確認）　WT100_Okuridata_11_AnySomeEntrySourceDataView","SP");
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
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00出荷予定一括登録（任意届先 データ内容確認）.png");
			}
		});
		
		JLabel LB_Msg	= B100_FrameParts.JLabelSet(  20,50,300,20,"以下のデータを登録しようとしています",11,0);
		main_fm.add(LB_Msg);
		
		Object[][] RtOkuridataAnySomeEntrySourceDataView = RtOkuridataAnySomeEntrySourceDataView();
		
		String[] columnNames01 = new String[RtOkuridataAnySomeEntrySourceDataView.length+1];
		
		columnNames01[0] = "Fg";
		for(int i=0;i<RtOkuridataAnySomeEntrySourceDataView.length;i++) {
			columnNames01[1+(int)RtOkuridataAnySomeEntrySourceDataView[i][1]] = ""+RtOkuridataAnySomeEntrySourceDataView[i][3];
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
		
		for(int i=0;i<RtOkuridataAnySomeEntrySourceDataView.length;i++) {
			if("int".equals((String)RtOkuridataAnySomeEntrySourceDataView[i][2])||"float".equals((String)RtOkuridataAnySomeEntrySourceDataView[i][2])) {
				column = columnModel01.getColumn(1+(int)RtOkuridataAnySomeEntrySourceDataView[i][1]);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRenderer());
			}else {
				column = columnModel01.getColumn(1+(int)RtOkuridataAnySomeEntrySourceDataView[i][1]);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
			}
		}
		//スクロール用設定
		JScrollPane scpn01 = B100_FrameParts.JScrollPaneSet(10,100,860,500,tb01);
		main_fm.add(scpn01);
		
		if(null!=EntryData) {
			for(int i=0;i<EntryData.length;i++) {
				Object[] SetOb = new Object[RtOkuridataAnySomeEntrySourceDataView().length+1];
				SetOb[0]	= false;
				for(int i01=0;i01<EntryData[i].length;i01++) {
					SetOb[i01+1]	= EntryData[i][i01];
				}
				MainFmTableModel.addRow(SetOb);
			}
		}
		
		//CSVボタン
		JButton CsvBtn = B100_FrameParts.BtnSet(				 10,635,100,20,"csv出力",11);
		main_fm.add(CsvBtn);
		
		//Excel出力ボタン
		JButton ExcelBtn = B100_FrameParts.BtnSet(				130,635,100,20,"Excel出力",11);
		main_fm.add(ExcelBtn);
		
		RenewFg = true;
		main_fm.setVisible(true);
		
		//登録ボタン押下時の挙動
		entry_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				String[] TableCol = B100_TableControl.TableFieldNameRt(tb01);
				int RowCount = MainFmTableModel.getRowCount();
				Object[][] CheckOb = new Object[RowCount][TableCol.length-1];
				for(int i=0;i<RowCount;i++) {
					for(int i01=1;i01<TableCol.length;i01++) {
						CheckOb[i][i01-1] = ""+MainFmTableModel.getValueAt(i, i01);
					}
				}
				CheckOb = CheckObTrim(CheckOb);
				if(0<CheckOb.length) {
					ArrayList<String> ErrMsg = ErrCheck(CheckOb);
					
					if(null!=ErrMsg && 0<ErrMsg.size()) {
						ErrView(ErrMsg);
					}else {
						Object[][] SetObRt	= SetObRt(CheckOb);
						
						JOptionPane.showMessageDialog(null, "エラーチェック完了\n引き続き登録内容表示します\n内容確認して登録してください");
						
						SetX=main_fm.getX();
						SetY=main_fm.getY();
		
						main_fm.setVisible(false);
						main_fm.dispose();
						WT100_OkuriData_06_ArrayEntrySetDataView.OkuriDataArrayEntrySetDataView(SetX+10,SetY+10,SetObRt);
					}
				}else {
					JOptionPane.showMessageDialog(null, "対象データがないな");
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
					B100_TableControl.TableOutPutCsv("出力先選択","出荷指示登録データ確認結果",tb01);
					RenewFg = true;
				}
			}
		});
		
		//エクセル出力ボタン押下時の挙動
		ExcelBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					B100_TableControl.TableOutPutExcel("出力先選択","出荷指示登録データ確認結果",tb01);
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
				WT100_Okuridata_10_AnySomeEntry.OkuridataAnySomeEntry(0,0);
			}
		});
	}
	private static Object[][] SetObRt(Object[][] CheckOb){
		Object[][] SetObRt = new Object[CheckOb.length][WT100_OkuriData_06_ArrayEntrySetDataView.RtSetDataDefinition().length];
		
		return SetObRt;
	}
	public static ArrayList<String> ErrCheck(Object[][] CheckOb){
		ArrayList<String> ErrMsg = new ArrayList<String>();
		//必須項目チェック
		//商品変換エラーチェック
		//※住所名称めちゃくちゃでも文字列あれば通ります
		
		ArrayList<String> TgtClGpCd	= new ArrayList<String>();
		ArrayList<String> TgtClCd	= new ArrayList<String>();
		ArrayList<String> TgtClItemCd	= new ArrayList<String>();
		
		for(int i=0;i<CheckOb.length;i++) {
			String	GetClWh			= (String)CheckOb[i][ColClWh];
			String	GetClCd			= (String)CheckOb[i][ColClCd];
			String	GetPlanDate		= (String)CheckOb[i][ColPlanDate];
			String	GetClDeliNo		= (String)CheckOb[i][ColClDeliNo];
			String	GetDeName		= (String)CheckOb[i][ColDeName];
			String	GetDePost		= (String)CheckOb[i][ColDePost];
			String	GetDeAdd01		= (String)CheckOb[i][ColDeAdd01];
			String	GetDeAdd02		= (String)CheckOb[i][ColDeAdd02];
			String	GetDeTel		= (String)CheckOb[i][ColDeTel];
			String	GetClItemCd		= (String)CheckOb[i][ColClItemCd];
			String	Getlot			= (String)CheckOb[i][Collot];
			String	GetExpDate		= (String)CheckOb[i][ColExpDate];
			int	GetPlanQty			= (int)CheckOb[i][ColPlanQty];
			String	GetHdCom		= (String)CheckOb[i][ColHdCom];
			String	GetMsCom		= (String)CheckOb[i][ColMsCom];
			
			if(!"".equals(TgtClItemCd)) {
				TgtClItemCd.add(GetClItemCd);
			}
		}
		
		ItemComversionMstRt(TgtClGpCd,TgtClCd,TgtClItemCd);
		
		
		
		
		return ErrMsg;
	}
	
	private static Object[][] CheckObTrim(Object[][] CheckOb){
		Object[][] RtOkuridataAnySomeEntrySourceDataView	= RtOkuridataAnySomeEntrySourceDataView();
		
		int RowCount = 0;
		for(int i=0;i<CheckOb.length;i++) {
			for(int i01=0;i01<RtOkuridataAnySomeEntrySourceDataView.length;i01++){
				switch((String)RtOkuridataAnySomeEntrySourceDataView[i01][2]) {
					case "String":
						CheckOb[i][(int)RtOkuridataAnySomeEntrySourceDataView[i01][1]]	= B100_TextControl.Trim(""+CheckOb[i][(int)RtOkuridataAnySomeEntrySourceDataView[i01][1]]);
						break;
					case "int":
						CheckOb[i][(int)RtOkuridataAnySomeEntrySourceDataView[i01][1]]	= B100_TextControl.TextToInt(""+CheckOb[i][(int)RtOkuridataAnySomeEntrySourceDataView[i01][1]]);
						break;
					case "float":
						CheckOb[i][(int)RtOkuridataAnySomeEntrySourceDataView[i01][1]]	= B100_TextControl.TextToFloat(""+CheckOb[i][(int)RtOkuridataAnySomeEntrySourceDataView[i01][1]]);
						break;
					case "Date":
						CheckOb[i][(int)RtOkuridataAnySomeEntrySourceDataView[i01][1]]	= B100_TextControl.TextToDate(""+CheckOb[i][(int)RtOkuridataAnySomeEntrySourceDataView[i01][1]]);
						break;
					default:
						CheckOb[i][(int)RtOkuridataAnySomeEntrySourceDataView[i01][1]]	= B100_TextControl.Trim(""+CheckOb[i][(int)RtOkuridataAnySomeEntrySourceDataView[i01][1]]);
						break;
				}
			}
			if(0==(int)CheckOb[i][ColPlanQty]||
					("".equals((String)CheckOb[i][ColDeName])
							&&"".equals((String)CheckOb[i][ColDeAdd01])
							&&"".equals((String)CheckOb[i][ColDeAdd02])
							&&"".equals((String)CheckOb[i][ColDeTel])
							&&"".equals((String)CheckOb[i][ColClItemCd])
							)
					) {
			}else {
				RowCount	= RowCount+1;
			}
		}
		
		Object[][] Rt = new Object[RowCount][RtOkuridataAnySomeEntrySourceDataView.length];
		RowCount = 0;
		for(int i=0;i<CheckOb.length;i++) {
			if(0==(int)CheckOb[i][ColPlanQty]||
					("".equals((String)CheckOb[i][ColDeName])
							&&"".equals((String)CheckOb[i][ColDeAdd01])
							&&"".equals((String)CheckOb[i][ColDeAdd02])
							&&"".equals((String)CheckOb[i][ColDeTel])
							&&"".equals((String)CheckOb[i][ColClItemCd])
							)
					) {
			}else {
				for(int i01=0;i01<CheckOb[i].length;i01++) {
					Rt[RowCount][i01]	= CheckOb[i][i01];
				}
				
				RowCount	= RowCount+1;
			}
		}
		return Rt;
	}
	
	private static Object[][] ItemComversionMstRt(ArrayList<String> TgtClGpCd,ArrayList<String> TgtClCd,ArrayList<String> TgtClItemCd){
		ArrayList<String> SearchClGpCd 		= TgtClGpCd;					//荷主グループコード
		ArrayList<String> SearchClCd 		= TgtClCd;						//荷主コード
		ArrayList<String> SearchItemCd 		= new ArrayList<String>();		//商品コード
		ArrayList<String> SearchClItemCd 	= TgtClItemCd;					//荷主商品コード
		ArrayList<String> SearchItemName 	= new ArrayList<String>();		//商品名
		boolean AllSearch = false;
		
		Object[][] ItemComversionMstRt = M100_ItemComversionMstRt.ItemComversionMstRt(
				SearchClGpCd,			//荷主グループコード
				SearchClCd,				//荷主コード
				SearchItemCd,			//商品コード
				SearchClItemCd,			//荷主商品コード
				SearchItemName,			//商品名
				AllSearch);
		
		return ItemComversionMstRt;
	}
	
	private static void ErrView(ArrayList<String>ErrMsg) {
		//必要フォルダを生成する
		String FLD_PATH = A00000_Main.MainFLD+"\\OkuriDataControl";
		B100_FolderCheck.FLD_CHECK(FLD_PATH);
		FLD_PATH = A00000_Main.MainFLD+"\\OkuriDataControl\\PlanEntry";
		B100_FolderCheck.FLD_CHECK(FLD_PATH);
		FLD_PATH = A00000_Main.MainFLD+"\\OkuriDataControl\\PlanEntry\\Err";
		B100_FolderCheck.FLD_CHECK(FLD_PATH);
		FLD_PATH = A00000_Main.MainFLD+"\\OkuriDataControl\\PlanEntry\\BK";
		B100_FolderCheck.FLD_CHECK(FLD_PATH);
		
		//ファイルに出力
		String NowDTM=B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1].replace(" ", "").replace("/", "").replace(":", "");
		
		FLD_PATH = A00000_Main.MainFLD+"\\OkuriDataControl\\PlanEntry\\Err";
		
		String ErrFP = FLD_PATH+"\\ERR"+NowDTM+".txt";
		
		B100_TextExport.txt_exp2(ErrMsg, ErrFP,"UTF-8");
		
		//古いエラーデータ削除
		B100_FolderCheck.ToolsOldFileDeleteWhereFileName(FLD_PATH ,"ERR",B100_DefaultVariable.ErrTxtDelete);
		
		//ファイル開く
		File file = new File(ErrFP);
		Desktop desktop = Desktop.getDesktop();
		try {
			desktop.open(file);
		} catch (IOException e1) {
			e1.printStackTrace();
		}
	}
	
}