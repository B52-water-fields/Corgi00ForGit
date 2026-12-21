import java.awt.Desktop;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

public class WM100_CarMst_02_ExcelEntry{
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	public static void CarMstExcelEntry(int x,int y,String TgtFilePath) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;

		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,600,200,"Corgi00車輛マスタ登録（エクセル）　WM100_CarMst_01_RenewAndCreate","");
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
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00車輛マスタ登録（エクセル）.png");
			}
		});
		main_fm.add(entry_btn);
		
		String SheetName = "";
		
		final String[] SheetList = B100_ExcelControl.ExcelSheetList(TgtFilePath);
		
		if(1==SheetList.length) {
			SheetName = SheetList[0];
		}
		
		JLabel LB_SheetList				= B100_FrameParts.JLabelSet(		 20, 45,300,20,"登録するシートを選択してください"		,11,0);
		final JComboBox   TB_SheetList	= B100_FrameParts.JComboBoxSet( 	 20, 70,250,20,SheetList,11);	//シート一覧
		
		main_fm.add(LB_SheetList);
		main_fm.add(TB_SheetList);	//シート一覧
		
		main_fm.setVisible(true);
		RenewFg = true;
		
		//登録ボタン押下時の挙動
		entry_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				String SheetName = SheetList[TB_SheetList.getSelectedIndex()];
				
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				CarMstExcelEntryMain(0,0,TgtFilePath,SheetName);
			}
		});
		
		//EXITボタン押下時の挙動
		exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WM100_CarMst_00_Search.CarMstSearch(0, 0);
			}
		});
		
	}
	
	public static void CarMstExcelEntryMain(int x,int y,String TgtFilePath,String SheetName) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,750,800,"Corgi00車輛マスタ登録（エクセル）WM100_CarMst_01_RenewAndCreate","");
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
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00車輛マスタ登録（エクセル）.png");
			}
		});
		Object[][] RtCarMstRt	= M100_CarMstRt.RtCarMstRt();
		
		String[] NeedCol = {
				 (String)RtCarMstRt[M100_CarMstRt.ColWHCD][3]
				,(String)RtCarMstRt[M100_CarMstRt.ColShippingCompanyCd][3]
				,(String)RtCarMstRt[M100_CarMstRt.ColCarCd][3]
				,(String)RtCarMstRt[M100_CarMstRt.ColCarName01][3]
				,(String)RtCarMstRt[M100_CarMstRt.ColCarName02][3]
				,(String)RtCarMstRt[M100_CarMstRt.ColCarName03][3]
				,(String)RtCarMstRt[M100_CarMstRt.ColDriverCd][3]
				,(String)RtCarMstRt[M100_CarMstRt.ColPTMSCD][3]
				,(String)RtCarMstRt[M100_CarMstRt.ColDelFg][3]
		};
		int[] TgtCol = {
				 -1	//担当倉庫
				,-1	//運送会社CD
				,-1	//車輛CD
				,-1	//車輛表記名
				,-1	//車輛正式名
				,-1	//車輛略名
				,-1	//乗務員CD
				,-1	//基幹システム車輛コード
				,-1	//削除フラグ
				};
		
		JLabel LB_SheetList	= B100_FrameParts.JLabelSet(	10, 40,600,20,"以下のデータを登録しようとしています",11,0);
		main_fm.add(LB_SheetList);
		
		String[] columnNames01 = {
				 "FG"
				,(String)RtCarMstRt[M100_CarMstRt.ColWHCD][3]
				,(String)RtCarMstRt[M100_CarMstRt.ColWHName][3]
				,(String)RtCarMstRt[M100_CarMstRt.ColShippingCompanyCd][3]
				,(String)RtCarMstRt[M100_CarMstRt.ColShippingCompanyName01][3]
				,(String)RtCarMstRt[M100_CarMstRt.ColShippingCompanyName02][3]
				,(String)RtCarMstRt[M100_CarMstRt.ColShippingCompanyName03][3]
				,(String)RtCarMstRt[M100_CarMstRt.ColCarCd][3]
				,(String)RtCarMstRt[M100_CarMstRt.ColCarName01][3]
				,(String)RtCarMstRt[M100_CarMstRt.ColCarName02][3]
				,(String)RtCarMstRt[M100_CarMstRt.ColCarName03][3]	
				,(String)RtCarMstRt[M100_CarMstRt.ColDriverCd][3]
				,(String)RtCarMstRt[M100_CarMstRt.ColUserName01][3]
				,(String)RtCarMstRt[M100_CarMstRt.ColUserName02][3]
				,(String)RtCarMstRt[M100_CarMstRt.ColUserName03][3]
				,(String)RtCarMstRt[M100_CarMstRt.ColPTMSCD][3]
				,(String)RtCarMstRt[M100_CarMstRt.ColDelFg][3]	
				};
		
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
		
		column = columnModel01.getColumn( 0);	column.setPreferredWidth( 30*A00000_Main.Mul/A00000_Main.Div);
		column = columnModel01.getColumn( 1);	column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	//担当倉庫
		column = columnModel01.getColumn( 2);	column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	//倉庫名
		column = columnModel01.getColumn( 3);	column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	//運送会社CD
		column = columnModel01.getColumn( 4);	column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	//運送会社表記名
		column = columnModel01.getColumn( 5);	column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	//運送会社正式名
		column = columnModel01.getColumn( 6);	column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	//運送会社略名
		column = columnModel01.getColumn( 7);	column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	//車輛CD
		column = columnModel01.getColumn( 8);	column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	//車輛表記名
		column = columnModel01.getColumn( 9);	column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	//車輛正式名
		column = columnModel01.getColumn(10);	column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	//車輛略名
		column = columnModel01.getColumn(11);	column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	//乗務員CD
		column = columnModel01.getColumn(12);	column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	//ユーザー名1
		column = columnModel01.getColumn(13);	column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	//ユーザー名2
		column = columnModel01.getColumn(14);	column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	//ユーザー名3
		column = columnModel01.getColumn(15);	column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	//基幹システム車輛コード
		column = columnModel01.getColumn(16);	column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	//削除フラグ
		
		//スクロール用設定
		JScrollPane scpn01 = B100_FrameParts.JScrollPaneSet(10,65,700,600,tb01);
		main_fm.add(scpn01);
		
		//ヘッダ行取得⇒フィールド名判定
		//必要フィールドなければシート選択に戻る
		Object[][] HeaderRead = B100_ExcelControl.ExcelRead2(TgtFilePath,SheetName,1,0);
		boolean ErrFg = false;

		if(null==HeaderRead||0==HeaderRead.length) {
			ErrFg = true;
		}else {
			for(int i01=0;i01<NeedCol.length;i01++) {
				boolean UnHitFg = true;
				
				for(int i02=0;i02<HeaderRead[0].length;i02++) {
					if(NeedCol[i01].equals(""+HeaderRead[0][i02])) {
						UnHitFg = false;
						TgtCol[i01] = i02;
						
						i02=1+HeaderRead[0].length;
					}
				}
				if(UnHitFg) {
					ErrFg = true;
				}
			}
		}
		
		if(ErrFg) {
			SetX=main_fm.getX();
			SetY=main_fm.getY();

			main_fm.setVisible(false);
			main_fm.dispose();
			JOptionPane.showMessageDialog(null, "ヘッダ行で取込ファイルのレイアウト判別ができませんでした。\n確認しやがれください\n"
										 			+(String)RtCarMstRt[M100_CarMstRt.ColWHCD][3]
													+","+(String)RtCarMstRt[M100_CarMstRt.ColShippingCompanyCd][3]
													+","+(String)RtCarMstRt[M100_CarMstRt.ColCarCd][3]
													+","+(String)RtCarMstRt[M100_CarMstRt.ColCarName01][3]
													+","+(String)RtCarMstRt[M100_CarMstRt.ColCarName02][3]
													+","+(String)RtCarMstRt[M100_CarMstRt.ColCarName03][3]
													+",\n"+(String)RtCarMstRt[M100_CarMstRt.ColDriverCd][3]
													+","+(String)RtCarMstRt[M100_CarMstRt.ColPTMSCD][3]
													+","+(String)RtCarMstRt[M100_CarMstRt.ColDelFg][3]
													+","+"\n"
													+"がヘッダに必要です");
			
			CarMstExcelEntry(0,0,TgtFilePath);
		}else {
			int[] ClmnType = new int[HeaderRead[0].length];
			for(int i=0;i<ClmnType.length;i++) {ClmnType[i]=1;}
			
			ClmnType[TgtCol[ 0]]=1;	//担当倉庫
			ClmnType[TgtCol[ 1]]=1;	//運送会社CD
			ClmnType[TgtCol[ 2]]=1;	//車輛CD
			ClmnType[TgtCol[ 3]]=1;	//車輛表記名
			ClmnType[TgtCol[ 4]]=1;	//車輛正式名
			ClmnType[TgtCol[ 5]]=1;	//車輛略名
			ClmnType[TgtCol[ 6]]=1;	//乗務員CD
			ClmnType[TgtCol[ 7]]=1;	//基幹システム車輛コード
			ClmnType[TgtCol[ 8]]=1;	//削除フラグ
			
			Object[][] ExcelRead = B100_ExcelControl.ExcelRead(TgtFilePath,SheetName,ClmnType,true);
			
			if(0<ExcelRead.length&&ClmnType.length<=ExcelRead[0].length) {
				//倉庫マスタ
				//運送会社マスタ
				//ユーザーマスタ
				//コードアラート
				ArrayList<String> TgtWHCD = new ArrayList<String>();
				ArrayList<String> TgtShippingCompanyCd = new ArrayList<String>();
				ArrayList<String> TgtUserCd = new ArrayList<String>();
				
				for(int i=0;i<ExcelRead.length;i++) {
					for(int i01=0;i01<ExcelRead[i].length;i01++) {
						if(null==ExcelRead[i][i01]) {ExcelRead[i][i01]="";}
						ExcelRead[i][i01] = B100_TextControl.Trim(""+ExcelRead[i][i01]);
					}
					
					if(!"".equals(""+ExcelRead[i][TgtCol[ 0]])) {TgtWHCD.add(				""+ExcelRead[i][TgtCol[ 0]]);}
					if(!"".equals(""+ExcelRead[i][TgtCol[ 1]])) {TgtShippingCompanyCd.add(	""+ExcelRead[i][TgtCol[ 1]]);}
					if(!"".equals(""+ExcelRead[i][TgtCol[ 6]])) {TgtUserCd.add(				""+ExcelRead[i][TgtCol[ 6]]);}
				}
				
				Object[][] WhMstRt = WhMstRt(TgtWHCD);
				Object[][] ShippingCompanyMstRt = ShippingCompanyMstRt(TgtShippingCompanyCd);
				Object[][] UserMstRt = UserMstRt(TgtUserCd);
				
				
				ArrayList<String> ErrMsg = new ArrayList<String>();
				
				
				for(int i=0;i<ExcelRead.length;i++) {
					if(!"".equals(""+ExcelRead[i][TgtCol[ 0]])||!"".equals(""+ExcelRead[i][TgtCol[ 1]])||!"".equals(""+ExcelRead[i][TgtCol[ 2]])) {
						Object[] SetOb = new Object[17];
						SetOb[ 0] = false;
						SetOb[ 1] = ""+ExcelRead[i][TgtCol[ 0]];	//担当倉庫
						SetOb[ 2] = "";	//倉庫名
						SetOb[ 3] = ""+ExcelRead[i][TgtCol[ 1]];	//運送会社CD
						SetOb[ 4] = "";	//運送会社表記名
						SetOb[ 5] = "";	//運送会社正式名
						SetOb[ 6] = "";	//運送会社略名
						SetOb[ 7] = ""+ExcelRead[i][TgtCol[ 2]];	//車輛CD
						SetOb[ 8] = ""+ExcelRead[i][TgtCol[ 3]];	//車輛表記名
						SetOb[ 9] = ""+ExcelRead[i][TgtCol[ 4]];	//車輛正式名
						SetOb[10] = ""+ExcelRead[i][TgtCol[ 5]];	//車輛略名
						SetOb[11] = ""+ExcelRead[i][TgtCol[ 6]];	//乗務員CD
						SetOb[12] = "";	//ユーザー名1
						SetOb[13] = "";	//ユーザー名2
						SetOb[14] = "";	//ユーザー名3
						SetOb[15] = ""+ExcelRead[i][TgtCol[ 7]];	//基幹システム車輛コード
						SetOb[16] = ""+ExcelRead[i][TgtCol[ 8]];	//削除フラグ
						
						for(int i01=1;i01<SetOb.length;i01++) {
							SetOb[i01] = B100_TextControl.Trim(""+SetOb[i01]);
						}
						
						SetOb[16] = B100_TextControl.num_only_String(""+SetOb[16]);	//削除区分
						
						if("".equals(""+SetOb[16])) {	//削除区分
							SetOb[16] = "0";
						}
						
						for(int i01=0;i01<B100_DefaultVariable.DelList[1].length;i01++) {
							boolean UnHitFg = true;
							if(B100_DefaultVariable.DelList[1][i01].equals(""+SetOb[16])) {
								UnHitFg = false;
							}
							if(UnHitFg) {
								SetOb[16] = "0";
							}
						}
						
						boolean UnHitFg = true;
						int wint = i+1;
						
						if(!"".equals(""+SetOb[ 1])) {
							UnHitFg = true;
							for(int i01=0;i01<WhMstRt.length;i01++) {
								if((""+SetOb[ 1]).equals(""+WhMstRt[i01][M100_WhMstRt.ColNoWHCD])) {
									SetOb[ 2] = ""+WhMstRt[i01][M100_WhMstRt.ColNoWHName];	//倉庫名
									UnHitFg = false;
								}
							}
							if(UnHitFg) {
								ErrMsg.add(wint+"行目エラー:("+SetOb[ 1]+")は未登録の倉庫コードです");
							}
						}else {
							ErrMsg.add(wint+"行目エラー:所属倉庫コードは必須です");
						}
						
						if(!"".equals(""+SetOb[ 3])) {
							UnHitFg = true;
							for(int i01=0;i01<ShippingCompanyMstRt.length;i01++) {
								if((""+SetOb[ 3]).equals(""+ShippingCompanyMstRt[i01][M100_ShippingCompanyMstRt.ColShippingCompanyCd])) {
									SetOb[ 4] = ""+ShippingCompanyMstRt[i01][M100_ShippingCompanyMstRt.ColShippingCompanyName01];	//運送会社表記名
									SetOb[ 5] = ""+ShippingCompanyMstRt[i01][M100_ShippingCompanyMstRt.ColShippingCompanyName02];	//運送会社正式名
									SetOb[ 6] = ""+ShippingCompanyMstRt[i01][M100_ShippingCompanyMstRt.ColShippingCompanyName03];	//運送会社略名
									UnHitFg = false;
								}
							}
							if(UnHitFg) {
								ErrMsg.add(wint+"行目エラー:("+SetOb[ 3]+")は未登録の運送会社コードです");
							}
						}else {
							ErrMsg.add(wint+"行目エラー:所属運送会社コードは必須です");
						}
						
						if(!"".equals(""+SetOb[11])) {
							UnHitFg = true;
							for(int i01=0;i01<UserMstRt.length;i01++) {
								if((""+SetOb[ 1]).equals(""+UserMstRt[i01][M100_UserMstRt.ColWHCD])
									&& (""+SetOb[ 3]).equals(""+UserMstRt[i01][M100_UserMstRt.ColShippingCompanyCd])
									&& (""+SetOb[11]).equals(""+UserMstRt[i01][M100_UserMstRt.ColUserCd])
									) {
									SetOb[12] = ""+UserMstRt[i01][M100_UserMstRt.ColUserName01];	//ユーザー名1
									SetOb[13] = ""+UserMstRt[i01][M100_UserMstRt.ColUserName02];	//ユーザー名2
									SetOb[14] = ""+UserMstRt[i01][M100_UserMstRt.ColUserName03];	//ユーザー名3
									UnHitFg = false;
								}
							}
							if(UnHitFg) {
								ErrMsg.add(wint+"行目エラー:("+SetOb[11]+")は未登録のユーザーコードです");
							}
						}
						MainFmTableModel.addRow(SetOb);
					}
				}
				if(null==ErrMsg||0==ErrMsg.size()) {
					main_fm.add(entry_btn);
				}else {
					//必要フォルダを生成する
					String FLD_PATH = A00000_Main.MainFLD+"\\MstControl";
					B100_FolderCheck.FLD_CHECK(FLD_PATH);
					FLD_PATH = A00000_Main.MainFLD+"\\MstControl\\CarMst";
					B100_FolderCheck.FLD_CHECK(FLD_PATH);
					FLD_PATH = A00000_Main.MainFLD+"\\MstControl\\CarMst\\Err";
					B100_FolderCheck.FLD_CHECK(FLD_PATH);
					FLD_PATH = A00000_Main.MainFLD+"\\MstControl\\CarMst\\BK";
					B100_FolderCheck.FLD_CHECK(FLD_PATH);
					
					//ファイルに出力
					
					String NowDTM=B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1].replace(" ", "").replace("/", "").replace(":", "");
					
					FLD_PATH = A00000_Main.MainFLD+"\\MstControl\\CarMst\\Err";
					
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
			main_fm.setVisible(true);
		}
		RenewFg = true;
		
		//登録ボタン押下時の挙動
		entry_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				int RowCount = MainFmTableModel.getRowCount();
				if(RenewFg&&0<RowCount) {
					RenewFg = false;
					String[][] SetString = {
							{"WHCD"					,"1","1"}	//担当倉庫
							,{"ShippingCompanyCd"	,"1","1"}	//運送会社CD
							,{"CarCd"				,"1","1"}	//車輛CD
							,{"CarName01"			,"1","1"}	//車輛表記名
							,{"CarName02"			,"1","1"}	//車輛正式名
							,{"CarName03"			,"1","1"}	//車輛略名
							,{"DriverCd"			,"1","1"}	//乗務員CD
							,{"PTMSCD"				,"1","1"}	//基幹システム車輛コード
							,{"EntryDate"			,"1","1"}	//データ登録日時
							,{"UpdateDate"			,"1","1"}	//データ更新日時
							,{"EntryUser"			,"1","1"}	//登録者コード
							,{"UpdateUser"			,"1","1"}	//更新者コード
							,{"DelFg"				,"1","1"}	//削除フラグ
							};
					
					String now_dtm = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1];
					
					String tgt_table = "KM0071_CARMST";
					String[][] field_name = new String[SetString.length][3];
					String[][] entry_data = new String[RowCount][SetString.length];
					String[] judg_field = new String[3];
					String[][] judg_data = new String[RowCount][3];
					String TgtDB = "NYANKO";
					int non_msg_fg = 0;
	
					judg_field[0] = "WHCD";					//倉庫コード
					judg_field[1] = "ShippingCompanyCd";	//運送会社CD
					judg_field[2] = "CarCd";				//ユーザーCD
					
					
					for(int i=0;i<SetString.length;i++) {
						field_name[i][0] = SetString[i][0];
						field_name[i][1] = SetString[i][1];
						field_name[i][2] = SetString[i][2];
					}
					for(int i=0;i<RowCount;i++) {
						judg_data[i][ 0] = ""+MainFmTableModel.getValueAt(i, 1);	//担当倉庫
						judg_data[i][ 1] = ""+MainFmTableModel.getValueAt(i, 3);	//運送会社CD
						judg_data[i][ 2] = ""+MainFmTableModel.getValueAt(i, 7);	//車輛CD
						
						entry_data[i][ 0] =	""+MainFmTableModel.getValueAt(i, 1);	//担当倉庫
						entry_data[i][ 1] = ""+MainFmTableModel.getValueAt(i, 3);	//運送会社CD
						entry_data[i][ 2] =	""+MainFmTableModel.getValueAt(i, 7);	//車輛CD
						entry_data[i][ 3] =	""+MainFmTableModel.getValueAt(i, 8);	//車輛表記名
						entry_data[i][ 4] =	""+MainFmTableModel.getValueAt(i, 9);	//車輛正式名
						entry_data[i][ 5] =	""+MainFmTableModel.getValueAt(i,10);	//車輛略名
						entry_data[i][ 6] =	""+MainFmTableModel.getValueAt(i,11);	//乗務員CD
						entry_data[i][ 7] =	""+MainFmTableModel.getValueAt(i,15);	//基幹システム車輛コード
						entry_data[i][ 8] =	now_dtm;	//データ登録日時
						entry_data[i][ 9] =	now_dtm;	//データ更新日時
						entry_data[i][10] =	"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName;	//登録者コード
						entry_data[i][11] =	"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName;	//更新者コード
						entry_data[i][12] =	""+MainFmTableModel.getValueAt(i,16);	//削除フラグ
					}
					
					A100_InsertUpdateSQL.RUN_SQLS_EU(tgt_table, field_name, entry_data, judg_field, judg_data, non_msg_fg,TgtDB);
					
					//ファイルバックアップ
					B100_FolderCheck.FileBackUpNormal(TgtFilePath) ;
					
					SetX=main_fm.getX();
					SetY=main_fm.getY();
	
					main_fm.setVisible(false);
					main_fm.dispose();
					WM100_CarMst_00_Search.CarMstSearch(0, 0);
					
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
				WM100_CarMst_00_Search.CarMstSearch(0, 0);
			}
		});
	}
	
	private static Object[][] WhMstRt(ArrayList<String> TgtWHCD){
		ArrayList<String> SearchWHCD = TgtWHCD;
		ArrayList<String> SearchWHName = new ArrayList<String>();
		ArrayList<String> SearchPost = new ArrayList<String>();
		ArrayList<String> SearchAdd = new ArrayList<String>();
		ArrayList<String> SearchTel = new ArrayList<String>();
		ArrayList<String> SearchFax = new ArrayList<String>();
		ArrayList<String> SearchMail = new ArrayList<String>();
		ArrayList<String> SearchCom = new ArrayList<String>();
		ArrayList<String> SearchPTMSCD = new ArrayList<String>();
		boolean AllSearch = false;
		
		Object[][] WhMstRt = M100_WhMstRt.WhMstRt(
				SearchWHCD,
				SearchWHName,
				SearchPost,
				SearchAdd,
				SearchTel,
				SearchFax,
				SearchMail,
				SearchCom,
				SearchPTMSCD,
				AllSearch);
		return WhMstRt;
	}
	
	private static Object[][] ShippingCompanyMstRt(ArrayList<String> TgtShippingCompanyCd){
		ArrayList<String> SearchShippingCompanyCd = TgtShippingCompanyCd;
		ArrayList<String> SearchCompanyName = new ArrayList<String>();
		ArrayList<String> SearchPost = new ArrayList<String>();
		ArrayList<String> SearchAdd = new ArrayList<String>();
		ArrayList<String> SearchTel = new ArrayList<String>();
		ArrayList<String> SearchFax = new ArrayList<String>();
		ArrayList<String> SearchMail = new ArrayList<String>();
		ArrayList<String> SearchCom = new ArrayList<String>();
		boolean AllSearch = false;
		
		Object[][] ShippingCompanyMstRt = M100_ShippingCompanyMstRt.ShippingCompanyMstRt(
				SearchShippingCompanyCd,
				SearchCompanyName,
				SearchPost,
				SearchAdd,
				SearchTel,
				SearchFax,
				SearchMail,
				SearchCom,
				AllSearch);
		return ShippingCompanyMstRt;
	}
	
	private static Object[][] UserMstRt(ArrayList<String> TgtUserCd){
		ArrayList<String> SearchWHCD = new ArrayList<String>();
		ArrayList<String> SearchShippingCompanyCd = new ArrayList<String>();
		ArrayList<String> SearchAuthorityFG = new ArrayList<String>();
		ArrayList<String> SearchUserCd = TgtUserCd;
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
		boolean AllSearch = false;
		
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