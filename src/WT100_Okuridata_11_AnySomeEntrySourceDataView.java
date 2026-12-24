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
		
		ArrayList<String> TgtClGpCd	= new ArrayList<String>();
		ArrayList<String> TgtClCd	= new ArrayList<String>();
		ArrayList<String> TgtClItemCd	= new ArrayList<String>();
		
		TgtClGpCd.add(A00000_Main.ClGp);
		TgtClCd.add(A00000_Main.ClCd);
		
		//対象となる荷主マスタ取得
		Object[][] ClMstRt	= ClMstRt(TgtClCd);
		String NiokuriJIS	= "00000";
		
		if(1==ClMstRt.length) {
			ArrayList<String> SearchPOST = new ArrayList<String>();
			SearchPOST.add((String)ClMstRt[0][M100_ClMstRt.ColPost]);
			Object[][] OkuriPost =PostRt(SearchPOST);
			for(int i=0;i<OkuriPost.length;i++) {
				NiokuriJIS	= (String)OkuriPost[i][M100_PostMstRt.ColMUNICIPALITY_CD];
			}
		}
		
		
		ArrayList<String> SearchPOST = new ArrayList<String>();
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
			SearchPOST.add(GetDePost);
		}
		
		//商品マスタ取得
		Object[][] ItemMstRt	= ItemMstRt(TgtClCd,TgtClItemCd);
		//商品変換マスタ取得
		Object[][] ItemComversionMstRt	= ItemComversionMstRt(TgtClGpCd,TgtClCd,TgtClItemCd);
		//届先情報からJIS市区町村コード判別するために郵便番号辞書取得
		Object[][] PostRt =PostRt(SearchPOST);
		ArrayList<String> CheckAddList	= new ArrayList<String>();
		
		for(int i=0;i<SetObRt.length;i++) {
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
			
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.Colcl_cd]					= GetClCd;			//荷主コード
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColInvoiceWHCD]			= GetClWh;			//倉庫コード
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColOkuriNo]				= "";				//送り状番号
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColClDeliNo]				= GetClDeliNo;		//荷主管理番号
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColPickupWHCD]			= GetClWh;			//集荷倉庫CD
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColPurposeFG]				= "0";				//目的フラグ
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColPlanDate]				= GetPlanDate;		//出荷予定日
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColShipDate]				= "";				//出荷実績日
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColSPPlanDate]			= "";				//着日指定
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColSPDate]					= "";				//着日実績
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColSPTimeFG]				= "";				//時間指定区分
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColSPTimeStr]				= "";				//時間指定開始
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColSPTimeEnd]				= "";				//時間指定終了
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColTotalWeight]			= (int)0;			//荷物重量
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColTotalSize]				= (float)0.0;		//荷物サイズ
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColTotalQty]				= (int)0;			//個口数
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliveryTypeCd]		= "";				//運送タイプ01
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliTypeName]			= "";				//運送タイプ名01
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliveryTypeCd02]		= "";				//運送タイプ02
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliTypeName02]		= "";				//運送タイプ名02
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliveryTypeCd03]		= "";				//運送タイプ03
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliTypeName03]		= "";				//運送タイプ名03
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliveryTypeCd04]		= "";				//運送タイプ04
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliTypeName04]		= "";				//運送タイプ名04
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliveryTypeCd05]		= "";				//運送タイプ05
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliTypeName05]		= "";				//運送タイプ名05
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColCodFG]					= (int)0;			//代引きフラグ
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColCodPayTotal]			= (int)0;			//代引き収受金額合計
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColCodPay]					= (int)0;			//代引き金額
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColCodConsumptionTax]	= (int)0;			//代引き消費税
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColChildrenFG]			= (int)0;			//赤黒区分
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColParentOkuriNo]			= "";				//親伝票番号
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColNiokuriCd]				= "";				//荷送り人コード
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColNiokuriDepartmentCd]	= "";				//部署CD
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColNiokuriName01]			= "";				//荷送り人名01
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColNiokuriName02]			= "";				//荷送り人名02
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColNiokuriName03]			= "";				//荷送り人名03
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColNiokuriPost]			= "";				//荷送り人郵便番号
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColNiokuriAdd01]			= "";				//荷送り人住所01
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColNiokuriAdd02]			= "";				//荷送り人住所02
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColNiokuriAdd03]			= "";				//荷送り人住所03
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColNioKuriTel]			= "";				//荷送り人TEL
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColNioKuriFax]			= "";				//荷送り人FAX
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColNioKuriMail]			= "";				//荷送り人MAIL
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColNiokuriMunicCd]		= "";				//荷送人市区町村CD
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliCd]					= "";				//荷届け先コード
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColClDeliCd]				= "";				//荷主荷届け先コード
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliDepartmentCd]		= "";				//部署CD
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliName01]			= GetDeName;		//荷届け先名01
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliName02]			= "";				//荷届け先名02
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliName03]			= "";				//荷届け先名03
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliPost]				= GetDePost;		//荷届け先郵便番号
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliAdd01]				= GetDeAdd01;		//荷届け先住所01
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliAdd02]				= GetDeAdd02;		//荷届け先住所02
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliAdd03]				= "";				//荷届け先住所03
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliTel]				= GetDeTel;			//荷届け先TEL
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliFax]				= "";				//荷届け先FAX
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliMail]				= "";				//荷届け先MAIL
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliMunicCd]			= "";				//荷届先市区町村CD
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColCom01]					= GetHdCom;			//コメント01
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColCom02]					= "";				//コメント02
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColCom03]					= "";				//コメント03
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColCom04]					= "";				//コメント04
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColCom05]					= "";				//コメント05
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColStatus]					= (int)0;			//状況
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColTaxFg]					= (int)0;			//税区分
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColTaxRate]				= B100_DefaultVariable.NormalTaxRate;		//税率
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliFee]				= (int)0;			//運賃
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColAddDeliFee01]			= (int)0;			//付帯費用1
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColAddDeliFee02]			= (int)0;			//付帯費用2
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColAddDeliFee03]			= (int)0;			//付帯費用3
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColHaighWayFee01]			= (int)0;			//実費精算分1（内税）
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColHaighWayFee02]			= (int)0;			//実費精算分2（内税）
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColConsumptionTax]		= (int)0;			//消費税
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColWithOutTaxTotal]		= (int)0;			//税別合計金額
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColTotalFee]				= (int)0;			//税込請求額合計
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColFeeFixFG]				= (int)0;			//金額確定フラグ
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColFeeFixDate]			= "";				//金額確定日時
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColReceiptStampFG]		= (int)0;			//受領印チェック
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColReceiptStampDate]		= "";				//受領印日時
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColInvoiceStatus]			= (int)0;			//請求ステータス
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColEntryDate]				= "";				//登録日
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColUpdateDate]			= "";				//更新日
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColEntryUser]				= "";				//登録者
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColUpdateUser]			= "";				//更新者
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColEntryPG]				= "";				//登録プログラム
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColUpdatePG]				= "";				//更新プログラム
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColUseFeeBasePtCd]		= "";				//適用運賃タリフCD
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColWmsStatus]				= (int)0;			//在庫管理ステータス
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColWmsShipDate]			= "";				//倉庫出荷日
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColCourseGpCd]			= "";				//コースグループコード
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColCourseCD]				= "";				//一次配車コースコード
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColCourseCDEda]			= "";				//一次配車コースコード枝番
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColPitGrp]					= "";				//一次配車払出ピットグループ
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColPit01]					= "";				//一次配車払出ピット01
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColPit02]					= "";				//一次配車払出ピット02
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColPit03]					= "";				//一次配車払出ピット03
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColPit04]					= "";				//一次配車払出ピット04
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColPit05]					= "";				//一次配車払出ピット05
			
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMscl_cd]				= GetClCd;			//荷主コード
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsInvoiceWHCD]			= GetClWh;			//倉庫コード
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsOkuriNo]				= "";				//送り状番号
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsMsNo]					=  (int)0;			//明細番号
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsDeliNo]				= "";				//出荷番号
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsDelliMsNo]			=  (int)0;			//出荷番号明細番号
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsClOrderNo]			= "";				//荷主管理番号
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsClGpCd]				= A00000_Main.ClGp;	//荷主グループコード
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsItemCd]				= "";				//商品コード
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsItemName01]			= "";				//品名01
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsItemName02]			= "";				//品名02
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsItemName03]			= "";				//品名03
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsUnitWeight]			= (float)0.0;		//単位重量
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsUnitSize]			= (float)0.0;		//単位サイズ
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsQty]					= (int)0;			//個数
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsPackingQty]			= GetPlanQty;		//荷姿数量
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsUnitName]			= "";				//明細単位
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsSubTotalWeight]		= (float)0.0;		//明細重量
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsSubTotalSize]		= (float)0.0;		//明細サイズ
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsUnitPrice]			= (float)0.0;		//単価
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsSubTotalPrice]		= (float)0.0;		//金額
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsCategoryCd]			= "";				//商品分類
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsCategoryName]		= "";				//商品分類名
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsTildFG]				= "";				//温度区分
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsTildName]			= "";				//温度区分名
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsCom01]				= GetMsCom;			//コメント01
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsCom02]				= "";				//コメント02
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsCom03]				= "";				//コメント03
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsCom04]				= "";				//コメント04
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsCom05]				= "";				//コメント05
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsEntryDate]			= "";				//登録日
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsUpdateDate]			= "";				//更新日
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsEntryUser]			= "";				//登録者
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsUpdateUser]			= "";				//更新者
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsLot]					= Getlot;			//ロット指定
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsExpDate]				= GetExpDate;		//賞味期限指定
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsPackingType]			= (int)0;			//荷姿タイプ
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsClItemCd]			= GetClItemCd;		//荷主商品CD
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsItemMDNo]			= "";				//型番
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsJanCd]				= "";				//JanCd
			
			if(1==ClMstRt.length) {				
				SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColNiokuriCd]				= NiokuriJIS;			//荷送り人コード
				SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColNiokuriDepartmentCd]	= "JIS";				//部署CD
				SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColNiokuriName01]			= (String)ClMstRt[0][M100_ClMstRt.ColCLName01];				//荷送り人名01
				SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColNiokuriName02]			= "";				//荷送り人名02
				SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColNiokuriName03]			= "";				//荷送り人名03
				SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColNiokuriPost]			= (String)ClMstRt[0][M100_ClMstRt.ColPost];				//荷送り人郵便番号
				SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColNiokuriAdd01]			= (String)ClMstRt[0][M100_ClMstRt.ColAdd01];				//荷送り人住所01
				SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColNiokuriAdd02]			= (String)ClMstRt[0][M100_ClMstRt.ColAdd02];				//荷送り人住所02
				SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColNiokuriAdd03]			= (String)ClMstRt[0][M100_ClMstRt.ColAdd03];				//荷送り人住所03
				SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColNioKuriTel]			= (String)ClMstRt[0][M100_ClMstRt.ColTel];				//荷送り人TEL
				SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColNioKuriFax]			= (String)ClMstRt[0][M100_ClMstRt.ColFax];				//荷送り人FAX
				SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColNioKuriMail]			= (String)ClMstRt[0][M100_ClMstRt.ColMail];				//荷送り人MAIL
				SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColNiokuriMunicCd]		= NiokuriJIS;				//荷送人市区町村CD
			}
			
			boolean UnHitFg = true;
			for(int i01=0;i01<ItemComversionMstRt.length;i01++) {
				String SetClItemCd		= (String)ItemComversionMstRt[i01][M100_ItemComversionMstRt.ColClItemCd];		//荷主商品コード
				String SetItemCd		= (String)ItemComversionMstRt[i01][M100_ItemComversionMstRt.ColItemCd];		//変換先商品コード
				int SetPackingType		= (int)ItemComversionMstRt[i01][M100_ItemComversionMstRt.ColPackingType];		//荷姿タイプ
				
				if(GetClItemCd.equals(SetClItemCd)) {
					SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsPackingType]			= SetPackingType;			//荷姿タイプ
					SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsItemCd]				= SetItemCd;				//商品コード
					i01=1+ItemComversionMstRt.length;
					UnHitFg	= false;
				}
			}
			if(UnHitFg) {
				for(int i01=0;i01<ItemMstRt.length;i01++) {
					String SetItemCd				= (String)ItemMstRt[i01][M100_ItemMstRt.ColItemCd];			//商品コード
					String SetClItemCd				= (String)ItemMstRt[i01][M100_ItemMstRt.ColClItemCd];			//荷主商品コード
					if(GetClItemCd.equals(SetClItemCd)) {
						SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsItemCd]				= SetItemCd;				//商品コード
						i01=ItemMstRt.length+1;
					}
				}
			}
			for(int i01=0;i01<ItemMstRt.length;i01++) {
				String SetClGpCd				= (String)ItemMstRt[i01][M100_ItemMstRt.ColClGpCd];				//荷主グループコード
				String SetCLGpName01			= (String)ItemMstRt[i01][M100_ItemMstRt.ColCLGpName01];			//荷主グループ標記名
				String SetItemCd				= (String)ItemMstRt[i01][M100_ItemMstRt.ColItemCd];				//商品コード
				String SetClItemCd				= (String)ItemMstRt[i01][M100_ItemMstRt.ColClItemCd];				//荷主商品コード
				String SetItemName01			= (String)ItemMstRt[i01][M100_ItemMstRt.ColItemName01];			//商品表記名
				String SetItemName02			= (String)ItemMstRt[i01][M100_ItemMstRt.ColItemName02];			//商品正式名
				String SetItemName03			= (String)ItemMstRt[i01][M100_ItemMstRt.ColItemName03];			//商品略名
				String SetDeliveryTypeCd01		= (String)ItemMstRt[i01][M100_ItemMstRt.ColDeliveryTypeCd01];	//運送タイプコード01
				String SetDeliveryTypeName01	= (String)ItemMstRt[i01][M100_ItemMstRt.ColDeliveryTypeName01];	//運送タイプ名01
				String SetDeliveryTypeCd02		= (String)ItemMstRt[i01][M100_ItemMstRt.ColDeliveryTypeCd02];	//運送タイプコード02
				String SetDeliveryTypeName02	= (String)ItemMstRt[i01][M100_ItemMstRt.ColDeliveryTypeName02];	//運送タイプ名02
				String SetDeliveryTypeCd03		= (String)ItemMstRt[i01][M100_ItemMstRt.ColDeliveryTypeCd03];	//運送タイプコード03
				String SetDeliveryTypeName03	= (String)ItemMstRt[i01][M100_ItemMstRt.ColDeliveryTypeName03];	//運送タイプ名03
				String SetDeliveryTypeCd04		= (String)ItemMstRt[i01][M100_ItemMstRt.ColDeliveryTypeCd04];	//運送タイプコード04
				String SetDeliveryTypeName04	= (String)ItemMstRt[i01][M100_ItemMstRt.ColDeliveryTypeName04];	//運送タイプ名04
				String SetDeliveryTypeCd05		= (String)ItemMstRt[i01][M100_ItemMstRt.ColDeliveryTypeCd05];	//運送タイプコード05
				String SetDeliveryTypeName05	= (String)ItemMstRt[i01][M100_ItemMstRt.ColDeliveryTypeName05];	//運送タイプ名05
				String SetPTMSCD				= (String)ItemMstRt[i01][M100_ItemMstRt.ColPTMSCD];				//基幹システム商品コード
				int SetCtQty					= (int)ItemMstRt[i01][M100_ItemMstRt.ColCtQty];					//カートン入数
				int SetCsQty					= (int)ItemMstRt[i01][M100_ItemMstRt.ColCsQty];					//ケース入数
				int SetPlQty					= (int)ItemMstRt[i01][M100_ItemMstRt.ColPlQty];					//パレット入数
				String SetJanCd					= (String)ItemMstRt[i01][M100_ItemMstRt.ColJanCd];					//JANCD
				String SetCtJan					= (String)ItemMstRt[i01][M100_ItemMstRt.ColCtJan];					//カートンバーコード
				String SetCsJan					= (String)ItemMstRt[i01][M100_ItemMstRt.ColCsJan];					//ケースバーコード
				String SetPlJan					= (String)ItemMstRt[i01][M100_ItemMstRt.ColPlJan];					//パレットバーコード
				String SetCtName				= (String)ItemMstRt[i01][M100_ItemMstRt.ColCtName];				//カートン商品名称
				String SetCsName				= (String)ItemMstRt[i01][M100_ItemMstRt.ColCsName];				//ケース商品名称
				String SetPlName				= (String)ItemMstRt[i01][M100_ItemMstRt.ColPlName];				//パレット商品名称
				String SetUnitName				= (String)ItemMstRt[i01][M100_ItemMstRt.ColUnitName];				//商品単位
				String SetCtUnitName			= (String)ItemMstRt[i01][M100_ItemMstRt.ColCtUnitName];			//カートン商品単位
				String SetCsUnitName			= (String)ItemMstRt[i01][M100_ItemMstRt.ColCsUnitName];			//ケース商品単位
				String SetPlUnitName			= (String)ItemMstRt[i01][M100_ItemMstRt.ColPlUnitName];			//パレット商品単位
				float SetItemWeight				= (float)ItemMstRt[i01][M100_ItemMstRt.ColItemWeight];			//商品重量
				float SetCtWeight				= (float)ItemMstRt[i01][M100_ItemMstRt.ColCtWeight];				//カートン重量
				float SetCsWeight				= (float)ItemMstRt[i01][M100_ItemMstRt.ColCsWeight];				//ケース重量
				float SetPlWeight				= (float)ItemMstRt[i01][M100_ItemMstRt.ColPlWeight];				//パレット重量
				float SetItemSize				= (float)ItemMstRt[i01][M100_ItemMstRt.ColItemSize];				//商品サイズ
				float SetCtSize					= (float)ItemMstRt[i01][M100_ItemMstRt.ColCtSize];					//カートンサイズ
				float SetCsSize					= (float)ItemMstRt[i01][M100_ItemMstRt.ColCsSize];					//ケースサイズ
				float SetPlSize					= (float)ItemMstRt[i01][M100_ItemMstRt.ColPlSize];					//パレットサイズ
				String SetRecomendLoc			= (String)ItemMstRt[i01][M100_ItemMstRt.ColRecomendLoc];			//推奨ロケ
				String SetItemMDNo				= (String)ItemMstRt[i01][M100_ItemMstRt.ColItemMDNo];				//商品モデル番号（型番）
				String SetCategoryCd			= (String)ItemMstRt[i01][M100_ItemMstRt.ColCategoryCd];			//商品カテゴリCD
				String SetCategoryName			= (String)ItemMstRt[i01][M100_ItemMstRt.ColCategoryName];			//商品カテゴリ名
				String SetItemColorCd			= (String)ItemMstRt[i01][M100_ItemMstRt.ColItemColorCd];			//商品カラーコード
				String SetItemColorName			= (String)ItemMstRt[i01][M100_ItemMstRt.ColItemColorName];		//商品カラー名
				String SetItemSizeCd			= (String)ItemMstRt[i01][M100_ItemMstRt.ColItemSizeCd];			//商品サイズコード
				String SetItemSizeName			= (String)ItemMstRt[i01][M100_ItemMstRt.ColItemSizeName];			//商品サイズ名
				String SetCom01					= (String)ItemMstRt[i01][M100_ItemMstRt.ColCom01];					//コメント1
				String SetCom02					= (String)ItemMstRt[i01][M100_ItemMstRt.ColCom02];					//コメント2
				String SetCom03					= (String)ItemMstRt[i01][M100_ItemMstRt.ColCom03];					//コメント3
				String SetTildFG				= (String)ItemMstRt[i01][M100_ItemMstRt.ColTildFG];				//温度区分
				String SetTildName				= (String)ItemMstRt[i01][M100_ItemMstRt.ColTildName];				//温度区分名
				String SetPictPass01			= (String)ItemMstRt[i01][M100_ItemMstRt.ColPictPass01];			//画像パス01
				String SetPictPass02			= (String)ItemMstRt[i01][M100_ItemMstRt.ColPictPass02];			//画像パス02
				String SetPictPass03			= (String)ItemMstRt[i01][M100_ItemMstRt.ColPictPass03];			//画像パス03
				String SetPictPass04			= (String)ItemMstRt[i01][M100_ItemMstRt.ColPictPass04];			//画像パス04
				String SetPictPass05			= (String)ItemMstRt[i01][M100_ItemMstRt.ColPictPass05];			//画像パス05
				int SetExpDateHowLong			= (int)ItemMstRt[i01][M100_ItemMstRt.ColExpDateHowLong];			//賞味期限日数
				String SetEntryDate				= (String)ItemMstRt[i01][M100_ItemMstRt.ColEntryDate];			//データ登録日時
				String SetUpdateDate			= (String)ItemMstRt[i01][M100_ItemMstRt.ColUpdateDate];			//データ更新日時
				String SetEntryUser				= (String)ItemMstRt[i01][M100_ItemMstRt.ColEntryUser];			//登録者コード
				String SetUpdateUser			= (String)ItemMstRt[i01][M100_ItemMstRt.ColUpdateUser];			//更新者コード
				int SetDelFg					= (int)ItemMstRt[i01][M100_ItemMstRt.ColDelFg];					//削除フラグ
				
				if(SetItemCd.equals((String)SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsItemCd])) {
					int UnitQty	= 1;
					float UnitWeight 	= (float)0;
					float UnitSize 		= (float)0;
					String UnitName		= "";
					String SetJan		= "";
					switch((int)SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsPackingType]	) {
						case 0:
							UnitWeight	= SetItemWeight;
							UnitSize	= SetItemSize;
							UnitName	= SetUnitName;
							SetJan		= SetJanCd;
							break;
						case 1:
							UnitQty		= SetCtQty;
							UnitWeight	= SetCtWeight;
							UnitSize	= SetCtSize;
							UnitName	= SetCtUnitName;
							SetJan		= SetCtJan;
							break;
						case 2:
							UnitQty		= SetCsQty;
							UnitWeight	= SetCsWeight;
							UnitSize	= SetCsSize;
							UnitName	= SetCsUnitName;
							SetJan		= SetCsJan;
							break;
						case 3:
							UnitQty		= SetPlQty;
							UnitWeight	= SetPlWeight;
							UnitSize	= SetPlSize;
							UnitName	= SetPlUnitName;
							SetJan		= SetPlJan;
							break;
						default:
							break;
					}
					if(0==UnitQty) {UnitQty = 1;}
					int SetQty = UnitQty*GetPlanQty;
					
					float Weight 	= Math.round((float)(UnitWeight*GetPlanQty)*1000);	Weight	= Weight/1000;
					float Size 		= Math.round((float)(UnitSize*GetPlanQty)*1000);	Size	= Size/1000;
					
					SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliveryTypeCd]		= SetDeliveryTypeCd01;				//運送タイプ01
					SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliTypeName]			= SetDeliveryTypeName01;			//運送タイプ名01
					SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliveryTypeCd02]		= SetDeliveryTypeCd02;				//運送タイプ02
					SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliTypeName02]		= SetDeliveryTypeName02;			//運送タイプ名02
					SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliveryTypeCd03]		= SetDeliveryTypeCd03;				//運送タイプ03
					SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliTypeName03]		= SetDeliveryTypeName03;			//運送タイプ名03
					SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliveryTypeCd04]		= SetDeliveryTypeCd04;				//運送タイプ04
					SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliTypeName04]		= SetDeliveryTypeName04;			//運送タイプ名04
					SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliveryTypeCd05]		= SetDeliveryTypeCd05;				//運送タイプ05
					SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliTypeName05]		= SetDeliveryTypeName05;			//運送タイプ名05
					
					SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsItemCd]				= SetItemCd;		//商品コード
					SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsItemName01]			= SetItemName01;	//品名01
					SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsItemName02]			= SetItemName02;	//品名02
					SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsItemName03]			= SetItemName03;	//品名03
					SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsUnitWeight]			= UnitWeight;		//単位重量
					SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsUnitSize]			= UnitSize;			//単位サイズ
					SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsQty]					= SetQty;			//個数
					SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsPackingQty]			= GetPlanQty;		//荷姿数量
					SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsUnitName]			= UnitName;			//明細単位
					SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsSubTotalWeight]		= Weight;			//明細重量
					SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsSubTotalSize]		= Size;				//明細サイズ
					SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsCategoryCd]			= SetCategoryCd;	//商品分類
					SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsCategoryName]		= SetCategoryName;	//商品分類名
					SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsTildFG]				= SetTildFG;		//温度区分
					SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsTildName]			= SetTildName;		//温度区分名
					SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsItemMDNo]			= SetItemMDNo;		//型番
					SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColMsJanCd]				= SetJan;			//JanCd
				}
			}
			String SetJIS	= "";
			boolean JISUnHitFg = true;
			for(int i01=0;i01<PostRt.length;i01++) {
				if(((String)SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliPost]).equals((String)PostRt[i01][M100_PostMstRt.ColPOST])) {
					SetJIS	= (String)PostRt[i01][M100_PostMstRt.ColMUNICIPALITY_CD];
					JISUnHitFg = false;
					i01=PostRt.length+1;
				}
			}
			SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliMunicCd]			= SetJIS;				//荷届先市区町村CD
			if(JISUnHitFg) {
				CheckAddList.add(GetDeAdd01+GetDeAdd02);
			}
		}
		if(0<CheckAddList.size()) {
			String[] AddList	 = new String[CheckAddList.size()];
			for(int i=0;i<CheckAddList.size();i++) {
				AddList[i]	= CheckAddList.get(i);
			}
			
			String[][] AddToMunicipality	= M100_PostMstRt.AddToMunicipality(AddList);
			
			for(int i=0;i<SetObRt.length;i++) {
				if("".equals((String)SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliMunicCd])) {
					String CST	= ""+SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliAdd01]+SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliAdd02];
					String SetJIS	= "00000";
					for(int i01=0;i01<AddToMunicipality.length;i01++) {
						if(CST.equals(AddToMunicipality[i01][0])) {
							SetJIS	= AddToMunicipality[i01][1];
						}
					}
					SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliMunicCd]	= SetJIS;
				}

				SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliCd]					= SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliMunicCd];				//荷届け先コード
				SetObRt[i][WT100_OkuriData_06_ArrayEntrySetDataView.ColDeliDepartmentCd]		= "JIS";				//部署CD
			}
		}
		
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
		
		TgtClGpCd.add(A00000_Main.ClGp);
		TgtClCd.add(A00000_Main.ClCd);
		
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
			
			int Row	= i+1;
			if(!A00000_Main.ClCd.equals(GetClCd)) {
				ErrMsg.add(Row+"行目エラー"+GetClCd+"は現在ログイン中の荷主と一致しません");
			}
			if(!A00000_Main.ClWh.equals(GetClWh)) {
				ErrMsg.add(Row+"行目エラー"+GetClWh+"は現在ログイン中の荷主担当倉庫と一致しません");
			}
			if("".equals(GetPlanDate)) {
				ErrMsg.add(Row+"行目エラー 出荷予定日は必須です");
			}
			if("".equals(GetDeName)) {
				ErrMsg.add(Row+"行目エラー 届先名は必須です");
			}
			if("".equals(GetDeAdd01)&&"".equals(GetDeAdd02)) {
				ErrMsg.add(Row+"行目エラー 届先住所は必須です");
			}
		}
		
		//商品マスタ取得
		Object[][] ItemMstRt	= ItemMstRt(TgtClCd,TgtClItemCd);
		//商品変換マスタ取得
		Object[][] ItemComversionMstRt	= ItemComversionMstRt(TgtClGpCd,TgtClCd,TgtClItemCd);
		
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
			
			boolean UnHitFg	= true;
			
			for(int i01=0;i01<ItemMstRt.length;i01++) {
				String CheckClItemCd				= (String)ItemMstRt[i01][M100_ItemMstRt.ColClItemCd];						//荷主商品コード
				if(CheckClItemCd.equals(GetClItemCd)) {
					UnHitFg	= false;
					i01=ItemMstRt.length+1;
				}
			}
			if(UnHitFg) {
				for(int i01=0;i01<ItemComversionMstRt.length;i01++) {
					String CheckClItemCd		= (String)ItemComversionMstRt[i01][M100_ItemComversionMstRt.ColClItemCd];		//荷主商品コード
					if(CheckClItemCd.equals(GetClItemCd)) {
						UnHitFg	= false;
						i01=ItemComversionMstRt.length+1;
					}
				}
			}
			
			int Row	= i+1;
			if(UnHitFg) {
				ErrMsg.add(Row+"行目エラー "+GetClItemCd+"は商品変換マスタに存在しません");
			}
		}
		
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
				CheckOb[i][ColDePost]	= B100_TextControl.num_only_String((String)CheckOb[i][ColDePost]);
				CheckOb[i][ColDeTel]	= B100_TextControl.num_only_String((String)CheckOb[i][ColDeTel]);
				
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
	
	private static Object[][] ItemMstRt(ArrayList<String> TgtClCd,ArrayList<String> TgtClItemCd){
		ArrayList<String> SearchClCd				= TgtClCd;					//荷主コード
		ArrayList<String> SearchClGpCd 				= new ArrayList<String>();	//荷主グループコード
		ArrayList<String> SearchItemCd 				= new ArrayList<String>();	//商品コード
		ArrayList<String> SearchClItemCd 			= TgtClItemCd;				//荷主商品コード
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
		boolean AllSearch = false;
		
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
		
		return ItemMstRt;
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
	
	private static Object[][] ClMstRt(ArrayList<String> TgtClCD){
		ArrayList<String> SearchClGpCD = new ArrayList<String>();
		ArrayList<String> SearchCLCD = TgtClCD;
		ArrayList<String> SearchCLName = new ArrayList<String>();
		ArrayList<String> SearchPost = new ArrayList<String>();
		ArrayList<String> searchAdd = new ArrayList<String>();
		ArrayList<String> SearchTel = new ArrayList<String>();
		ArrayList<String> SearchFax = new ArrayList<String>();
		ArrayList<String> SearchMail = new ArrayList<String>();
		ArrayList<String> SearchCom = new ArrayList<String>();
		ArrayList<String> SearchWHCD = new ArrayList<String>();
		boolean AllSearch = false;
		
		Object[][] ClMstRt = M100_ClMstRt.ClMstRt(
			SearchClGpCD,
			SearchCLCD,
			SearchCLName,
			SearchPost,
			searchAdd,
			SearchTel,
			SearchFax,
			SearchMail,
			SearchCom,
			SearchWHCD,
			AllSearch);
		
		return ClMstRt;
	}
	
	private static Object[][] PostRt(ArrayList<String> SearchPOST){
		//ArrayList<String> SearchPOST = new ArrayList<String>();
		ArrayList<String> SearchAdd = new ArrayList<String>();
		boolean AllSearch = false;
		boolean PostPerfectMatch = false;
		
		Object[][] PostRt = M100_PostMstRt.PostRt(
												SearchPOST,
												SearchAdd,
												AllSearch,
												PostPerfectMatch);
		return PostRt;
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