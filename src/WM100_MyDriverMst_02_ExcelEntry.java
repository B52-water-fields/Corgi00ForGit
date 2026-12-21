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
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

public class WM100_MyDriverMst_02_ExcelEntry{
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	
	static final int ColMyDriverListCd			= 0;
	static final int ColMyDriverListName			= 1;
	static final int ColUseWHCD					= 2;
	static final int ColUseWHName					= 3;
	static final int ColUseShippingCompanyCd		= 4;
	static final int ColUseShippingCompanyName	= 5;
	static final int ColUseUserCd					= 6;
	static final int ColUseUserName				= 7;
	
	public static void MyDriverMstExcelEntry(int x,int y,String TgtFilePath) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;

		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,600,200,"Corgi00俺の乗務員マスタ登録（エクセル）　WM100_MyDriverMst_03_ExcelEntry","");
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
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00俺の乗務員マスタ登録（エクセル）.png");
			}
		});
		main_fm.add(entry_btn);
		
		final String[] SheetList = B100_ExcelControl.ExcelSheetList(TgtFilePath);
		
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
				MyDriverMstExcelEntryMain(0,0,TgtFilePath,SheetName);
			}
		});
		
		//EXITボタン押下時の挙動
		exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WM100_MyDriverMst_00_Search.MyDriverMstSearch(0, 0);
			}
		});
	}
	
	public static void MyDriverMstExcelEntryMain(int x,int y,String TgtFilePath,String SheetName) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,850,800,"Corgi00コース配送先マスタ登録（エクセル）　WM100_CourseDeliveryMst_02_ExcelEntry","");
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
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00コース配送先マスタ登録（エクセル）.png");
			}
		});
		main_fm.add(entry_btn);
		
		Object[][] RtMyDriverMstRt = M100_MyDriverMstRt.RtMyDriverMstRt();
		
		Object[][] NeedCol = {
				 {RtMyDriverMstRt[M100_MyDriverMstRt.ColMyDriverListCd][3]			,1,0,ColMyDriverListCd}			//乗務員リストコード
				,{RtMyDriverMstRt[M100_MyDriverMstRt.ColMyDriverListName][3]			,1,1,ColMyDriverListName}		//乗務員リスト名
				,{RtMyDriverMstRt[M100_MyDriverMstRt.ColUseWHCD][3]					,1,2,ColUseWHCD}					//利用者所属倉庫コード
				,{RtMyDriverMstRt[M100_MyDriverMstRt.ColUseShippingCompanyCd][3]		,1,3,ColUseShippingCompanyCd}	//利用者所属運送会社CD
				,{RtMyDriverMstRt[M100_MyDriverMstRt.ColUseUserCd][3]					,1,4,ColUseUserCd}				//利用者CD
				};

		Object[][] AddNeedCol = {
				 {RtMyDriverMstRt[M100_MyDriverMstRt.ColUseWHName][3]					,1,NeedCol.length+0,ColUseWHName}					//利用者所属倉庫名
				,{RtMyDriverMstRt[M100_MyDriverMstRt.ColUseShippingCompanyName][3]	,1,NeedCol.length+1,ColUseShippingCompanyName}	//利用者所属運送会社名
				,{RtMyDriverMstRt[M100_MyDriverMstRt.ColUseUserName][3]				,1,NeedCol.length+2,ColUseUserName}				//利用者名
				};
		
		Object[][] ViewCol = new Object[NeedCol.length+AddNeedCol.length][4];
		for(int i01=0;i01<NeedCol.length;i01++) {
			for(int i02=0;i02<4;i02++) {
				ViewCol[i01][i02]	= NeedCol[i01][i02];
			}
		}
		for(int i01=NeedCol.length;i01<NeedCol.length+AddNeedCol.length;i01++) {
			for(int i02=0;i02<4;i02++) {
				ViewCol[i01][i02]	= AddNeedCol[i01-NeedCol.length][i02];
			}
		}
		
		JLabel LB_SheetList	= B100_FrameParts.JLabelSet(	10, 40,600,20,"以下のデータを登録しようとしています※データ内の重複はチェックしません",11,0);
		main_fm.add(LB_SheetList);
		
		String[] columnNames01 = new String[ViewCol.length+1];
		columnNames01[0] = "Fg";
		for(int i=0;i<ViewCol.length;i++) {columnNames01[(int)ViewCol[i][3]+1] = (String)ViewCol[i][0];}
		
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
		for(int i=0;i<ViewCol.length;i++) {
			if(0==(int)ViewCol[i][1]) {
				column = columnModel01.getColumn(i+1);	column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRenderer());	
			}else {
				column = columnModel01.getColumn(i+1);	column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	
			}
		}
		
		JScrollPane scpn01 = B100_FrameParts.JScrollPaneSet(10,65,800,600,tb01);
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
					if(((String)NeedCol[i01][0]).equals(""+HeaderRead[0][i02])) {
						UnHitFg = false;
						NeedCol[i01][2] = i02;
						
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
			
			String Msg = "ヘッダ行で取込ファイルのレイアウト判別ができませんでした。\n確認しやがれください\n";
			for(int i=0;i<NeedCol.length;i++) {
				if(0<i&&0==i%5) {
					Msg = Msg + (String)NeedCol[i][0] + ",\n";
				}else {
					Msg = Msg + (String)NeedCol[i][0] + ",";
				}
			}
			Msg = Msg+"\nがヘッダに必要です";
			
			JOptionPane.showMessageDialog(null, Msg);
			MyDriverMstExcelEntry(0,0,TgtFilePath);
		}else {
			int[] ClmnType = new int[HeaderRead[0].length];
			for(int i=0;i<ClmnType.length;i++) {ClmnType[i]=1;}
			
			for(int i01=0;i01<NeedCol.length;i01++) {
				ClmnType[(int)NeedCol[i01][2]]=(int)NeedCol[i01][1];
			}
			Object[][] ExcelRead = B100_ExcelControl.ExcelRead(TgtFilePath,SheetName,ClmnType,true);
			Object[][] CheckOb = new Object[ExcelRead.length][ViewCol.length];
					
			if(0<ExcelRead.length&&ClmnType.length<=ExcelRead[0].length) {
				for(int i=0;i<ExcelRead.length;i++) {
					for(int i01=0;i01<NeedCol.length;i01++) {
						CheckOb[i][(int)NeedCol[i01][3]]=ExcelRead[i][(int)NeedCol[i01][2]];
					}
				}
			}
			ArrayList<String> ErrMsg = ErrCheck(CheckOb);
			
			for(int i=0;i<CheckOb.length;i++) {
				Object[] SetOb = new Object[CheckOb[i].length+1];
				SetOb[0]	= false;
				for(int i01=0;i01<CheckOb[i].length;i01++) {
					SetOb[1+i01]	= CheckOb[i][i01];
				}
				MainFmTableModel.addRow(SetOb);
			}
			
			if(null!=ErrMsg && 0<ErrMsg.size()) {
				ErrView(ErrMsg);
				
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WM100_MyDriverMst_00_Search.MyDriverMstSearch(0, 0);
			}else {
				main_fm.setVisible(true);
			}
		}
		
		//登録ボタン押下時の挙動
		entry_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				RenewFg = false;
				int RowCount = MainFmTableModel.getRowCount();
				int ColCount = MainFmTableModel.getColumnCount();
				Object[][] CheckOb = new Object[RowCount][ColCount-1];
				
				for(int i=0;i<RowCount;i++){
					for(int i01=1;i01<ColCount;i01++) {
						CheckOb[i][i01-1] = ""+MainFmTableModel.getValueAt(i,i01);
					}
				}
				ArrayList<String> ErrMsg = ErrCheck(CheckOb);
				
				if(null!=ErrMsg && 0<ErrMsg.size()) {
					ErrView(ErrMsg);
				}else {
					int EntryCount = 0;
					int DriverListCdneedCount	= 0;
					for(int i=0;i<CheckOb.length;i++) {
						String GetMyDriverListCd			= B100_TextControl.Trim((String)CheckOb[i][ColMyDriverListCd]);
						String GetMyDriverListName			= B100_TextControl.Trim((String)CheckOb[i][ColMyDriverListName]);
						String GetUseWHCD					= B100_TextControl.Trim((String)CheckOb[i][ColUseWHCD]);
						String GetUseShippingCompanyCd		= B100_TextControl.Trim((String)CheckOb[i][ColUseShippingCompanyCd]);
						String GetUseUserCd					= B100_TextControl.Trim((String)CheckOb[i][ColUseUserCd]);
						String GetUseWHName					= B100_TextControl.Trim((String)CheckOb[i][ColUseWHName]);
						String GetUseShippingCompanyName	= B100_TextControl.Trim((String)CheckOb[i][ColUseShippingCompanyName]);
						String GetUseUserName				= B100_TextControl.Trim((String)CheckOb[i][ColUseUserName]);
						if("".equals(GetMyDriverListCd)&&"".equals(GetMyDriverListName)&&"".equals(GetUseWHCD)&&"".equals(GetUseShippingCompanyCd)) {
							
						}else {
							if("".equals(GetMyDriverListCd)) {
								DriverListCdneedCount	= DriverListCdneedCount+1;
							}
							EntryCount	= EntryCount+1;
						}
					}
					if(0<EntryCount) {
						String now_dtm = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1];
						
						String[] SetMyDriverListCd			= new String[EntryCount];	//乗務員リストコード
						String[] SetMyDriverListName		= new String[EntryCount];	//乗務員リスト名
						String[] SetUseWHCD					= new String[EntryCount];	//利用ユーザー所属倉庫コード
						String[] SetUseShippingCompanyCd	= new String[EntryCount];	//利用ユーザー所属運送会社CD
						String[] SetUseUserCd				= new String[EntryCount];	//利用ユーザーCD
						String[] SetEntryDate				= new String[EntryCount];	//登録日
						String[] SetUpdateDate				= new String[EntryCount];	//更新日
						String[] SetEntryUser				= new String[EntryCount];	//登録者
						String[] SetUpdateUser				= new String[EntryCount];	//更新者
						
						String[] MyDriverListCdGet	= M100_MyDriverMstRt.MyDriverListCdGet(DriverListCdneedCount);
						
						EntryCount = 0;
						DriverListCdneedCount	= 0;
						for(int i=0;i<CheckOb.length;i++) {
							String GetMyDriverListCd			= B100_TextControl.Trim((String)CheckOb[i][ColMyDriverListCd]);
							String GetMyDriverListName			= B100_TextControl.Trim((String)CheckOb[i][ColMyDriverListName]);
							String GetUseWHCD					= B100_TextControl.Trim((String)CheckOb[i][ColUseWHCD]);
							String GetUseShippingCompanyCd		= B100_TextControl.Trim((String)CheckOb[i][ColUseShippingCompanyCd]);
							String GetUseUserCd					= B100_TextControl.Trim((String)CheckOb[i][ColUseUserCd]);
							String GetUseWHName					= B100_TextControl.Trim((String)CheckOb[i][ColUseWHName]);
							String GetUseShippingCompanyName	= B100_TextControl.Trim((String)CheckOb[i][ColUseShippingCompanyName]);
							String GetUseUserName				= B100_TextControl.Trim((String)CheckOb[i][ColUseUserName]);
							if("".equals(GetMyDriverListCd)&&"".equals(GetMyDriverListName)&&"".equals(GetUseWHCD)&&"".equals(GetUseShippingCompanyCd)) {
								
							}else {
								SetMyDriverListCd[EntryCount]			= GetMyDriverListCd;		//乗務員リストコード
								SetMyDriverListName[EntryCount]			= GetMyDriverListName;		//乗務員リスト名
								SetUseWHCD[EntryCount]					= GetUseWHCD;				//利用ユーザー所属倉庫コード
								SetUseShippingCompanyCd[EntryCount]		= GetUseShippingCompanyCd;	//利用ユーザー所属運送会社CD
								SetUseUserCd[EntryCount]				= GetUseUserCd;				//利用ユーザーCD
								SetEntryDate[EntryCount]				= now_dtm;					//登録日
								SetUpdateDate[EntryCount]				= now_dtm;					//更新日
								SetEntryUser[EntryCount]				= "(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName;	//登録者
								SetUpdateUser[EntryCount]				= "(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName;	//更新者
								
								if("".equals(GetMyDriverListCd)) {
									SetMyDriverListCd[EntryCount]	= MyDriverListCdGet[DriverListCdneedCount];
									DriverListCdneedCount	= DriverListCdneedCount+1;
								}
								EntryCount	= EntryCount+1;
							}
						}
						
						String tgt_table = "KM0125_MyDriverMST";
						String TgtDB = "NYANKO";
						int non_msg_fg = 1;
						Object[][] SetString = {
								 {"MyDriverListCd"			,"1"	,"1"	,"Key"	,SetMyDriverListCd}			//乗務員リストコード
								,{"MyDriverListName"		,"1"	,"1"	,""		,SetMyDriverListName}		//乗務員リスト名
								,{"UseWHCD"					,"1"	,"1"	,""		,SetUseWHCD}				//利用ユーザー所属倉庫コード
								,{"UseShippingCompanyCd"	,"1"	,"1"	,""		,SetUseShippingCompanyCd}	//利用ユーザー所属運送会社CD
								,{"UseUserCd"				,"1"	,"1"	,""		,SetUseUserCd}				//利用ユーザーCD
								,{"EntryDate"				,"1"	,"0"	,""		,SetEntryDate}				//登録日
								,{"UpdateDate"				,"1"	,"1"	,""		,SetUpdateDate}				//更新日
								,{"EntryUser"				,"1"	,"0"	,""		,SetEntryUser}				//登録者
								,{"UpdateUser"				,"1"	,"1"	,""		,SetUpdateUser}				//更新者
								};
						A100_InsertUpdateSQL.InsertUpdateSomeRecord(SetString,tgt_table,TgtDB,non_msg_fg);
						
						//ファイルバックアップ
						B100_FolderCheck.FileBackUpNormal(TgtFilePath) ;
					}else {
						JOptionPane.showMessageDialog(null, "登録対象データは無かったです");
					}
					SetX=main_fm.getX();
					SetY=main_fm.getY();
	
					main_fm.setVisible(false);
					main_fm.dispose();
					WM100_MyDriverMst_00_Search.MyDriverMstSearch(0, 0);
				}
				RenewFg = true;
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
		
		//EXITボタン押下時の挙動
		exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WM100_MyDriverMst_00_Search.MyDriverMstSearch(0, 0);
			}
		});
	}
	private static ArrayList<String> ErrCheck(Object[][] CheckOb){
		ArrayList<String> ErrMsg = new ArrayList<String>();
		
		ArrayList<String>SearchUseWHCD					= new ArrayList<String>();
		ArrayList<String> SearchUseShippingCompanyCd 	= new ArrayList<String>();
		ArrayList<String> SearchUseUserCd 				= new ArrayList<String>();
		
		for(int i=0;i<CheckOb.length;i++) {
			for(int i01=0;i01<CheckOb[i].length;i01++) {
				if(null==CheckOb[i][i01]) {CheckOb[i][i01]	= "";}
			}
			
			String GetMyDriverListCd			= B100_TextControl.Trim((String)CheckOb[i][ColMyDriverListCd]);
			String GetMyDriverListName			= B100_TextControl.Trim((String)CheckOb[i][ColMyDriverListName]);
			String GetUseWHCD					= B100_TextControl.Trim((String)CheckOb[i][ColUseWHCD]);
			String GetUseShippingCompanyCd		= B100_TextControl.Trim((String)CheckOb[i][ColUseShippingCompanyCd]);
			String GetUseUserCd					= B100_TextControl.Trim((String)CheckOb[i][ColUseUserCd]);
			String GetUseWHName					= B100_TextControl.Trim((String)CheckOb[i][ColUseWHName]);
			String GetUseShippingCompanyName	= B100_TextControl.Trim((String)CheckOb[i][ColUseShippingCompanyName]);
			String GetUseUserName				= B100_TextControl.Trim((String)CheckOb[i][ColUseUserName]);
			
			if("".equals(GetMyDriverListCd)&&"".equals(GetMyDriverListName)&&"".equals(GetUseWHCD)&&"".equals(GetUseShippingCompanyCd)) {
				
			}else {
				boolean UnErrFg = true;
				int RowNo = i+1;
				/*コードなければ採番するのでエラーではない
				if("".equals(GetMyDriverListCd)) {
					UnErrFg = false;
					ErrMsg.add(RowNo+"行目エラー:俺の乗務員コードは必須です");
				}else {
					
				}
				*/
				if("".equals(GetMyDriverListName)) {
					UnErrFg = false;
					ErrMsg.add(RowNo+"行目エラー:俺の乗務員名称は必須です");
				}else {
					
				}
				if("".equals(GetUseWHCD)) {
					UnErrFg = false;
					ErrMsg.add(RowNo+"行目エラー:利用者倉庫コードは必須です");
				}else {
					SearchUseWHCD.add(GetUseWHCD);
				}
				if("".equals(GetUseShippingCompanyCd)) {
					UnErrFg = false;
					ErrMsg.add(RowNo+"行目エラー:利用者運送会社コードは必須です");
				}else {
					SearchUseShippingCompanyCd.add(GetUseShippingCompanyCd);
				}
				if("".equals(GetUseUserCd)) {
				}else {
					SearchUseUserCd.add(GetUseUserCd);
				}
			}
		}
		Object[][] WhMstRt	= WhMstRt(SearchUseWHCD);
		Object[][] ShippingCompanyMstRt	= ShippingCompanyMstRt(SearchUseShippingCompanyCd);
		Object[][] UserMstRt	= UserMstRt(SearchUseUserCd);
		
		for(int i=0;i<CheckOb.length;i++) {
			String GetMyDriverListCd			= B100_TextControl.Trim((String)CheckOb[i][ColMyDriverListCd]);
			String GetMyDriverListName			= B100_TextControl.Trim((String)CheckOb[i][ColMyDriverListName]);
			String GetUseWHCD					= B100_TextControl.Trim((String)CheckOb[i][ColUseWHCD]);
			String GetUseShippingCompanyCd		= B100_TextControl.Trim((String)CheckOb[i][ColUseShippingCompanyCd]);
			String GetUseUserCd					= B100_TextControl.Trim((String)CheckOb[i][ColUseUserCd]);
			String GetUseWHName					= B100_TextControl.Trim((String)CheckOb[i][ColUseWHName]);
			String GetUseShippingCompanyName	= B100_TextControl.Trim((String)CheckOb[i][ColUseShippingCompanyName]);
			String GetUseUserName				= B100_TextControl.Trim((String)CheckOb[i][ColUseUserName]);
			
			if("".equals(GetMyDriverListCd)&&"".equals(GetMyDriverListName)&&"".equals(GetUseWHCD)&&"".equals(GetUseShippingCompanyCd)) {
				
			}else {
				int RowNo = i+1;
				
				boolean UnHitFg = true;
				for(int i01=0;i01<WhMstRt.length;i01++) {
					
					String CheckWHCD		= (String)WhMstRt[i01][M100_WhMstRt.ColNoWHCD];		//倉庫コード
					String CheckWHName		= (String)WhMstRt[i01][M100_WhMstRt.ColNoWHName];		//拠点倉庫名
					if(GetUseWHCD.equals(CheckWHCD)) {
						
						CheckOb[i][ColUseWHName]	= CheckWHName;
						
						UnHitFg = false;
						i01=WhMstRt.length+1;
					}
				}
				if(UnHitFg) {
					ErrMsg.add(RowNo+"行目エラー:倉庫CD("+GetUseWHCD+")は倉庫マスタに存在しません");
				}
				
				UnHitFg = true;
				for(int i01=0;i01<ShippingCompanyMstRt.length;i01++) {
					String CheckShippingCompanyCd		=(String)ShippingCompanyMstRt[i01][M100_ShippingCompanyMstRt.ColShippingCompanyCd];		//運送会社CD
					String CheckShippingCompanyName01	=(String)ShippingCompanyMstRt[i01][M100_ShippingCompanyMstRt.ColShippingCompanyName01];	//運送会社表記名
					
					if(GetUseShippingCompanyCd.equals(CheckShippingCompanyCd)) {
						CheckOb[i][ColUseShippingCompanyName]	= CheckShippingCompanyName01;
						
						UnHitFg = false;
						i01=ShippingCompanyMstRt.length+1;
					}
				}
				if(UnHitFg) {
					ErrMsg.add(RowNo+"行目エラー:運送会社CD("+GetUseShippingCompanyCd+")は運送会社マスタに存在しません");
				}
				
				UnHitFg = true;
				if(!"".equals(GetUseUserCd)) {
					for(int i01=0;i01<UserMstRt.length;i01++) {
						String CheckWHCD					= (String)UserMstRt[i01][M100_UserMstRt.ColWHCD];						//倉庫コード
						String CheckShippingCompanyCd		= (String)UserMstRt[i01][M100_UserMstRt.ColShippingCompanyCd];		//運送会社CD
						String CheckUserCd					= (String)UserMstRt[i01][M100_UserMstRt.ColUserCd];					//ユーザーCD
						String CheckUserName01				= (String)UserMstRt[i01][M100_UserMstRt.ColUserName01];				//ユーザー名1
						
						if(GetUseWHCD.equals(CheckWHCD)
								&&GetUseShippingCompanyCd.equals(CheckShippingCompanyCd)
								&&GetUseUserCd.equals(CheckUserCd)
								) {
							CheckOb[i][ColUseUserName]	= CheckUserName01;
							
							UnHitFg = false;
							i01=UserMstRt.length+1;
						}
					}
					if(UnHitFg) {
						ErrMsg.add(RowNo+"行目エラー:ユーザーCD("+GetUseUserCd+")はユーザーマスタに存在しません");
					}
				}
			}
		}
		
		return ErrMsg;
	}
	
	private static Object[][] WhMstRt(ArrayList<String>SearchUseWHCD){
		ArrayList<String> SearchWHCD 	= SearchUseWHCD;
		ArrayList<String> SearchWHName 	= new ArrayList<String>();
		ArrayList<String> SearchPost 	= new ArrayList<String>();
		ArrayList<String> SearchAdd 	= new ArrayList<String>();
		ArrayList<String> SearchTel 	= new ArrayList<String>();
		ArrayList<String> SearchFax 	= new ArrayList<String>();
		ArrayList<String> SearchMail 	= new ArrayList<String>();
		ArrayList<String> SearchCom 	= new ArrayList<String>();
		ArrayList<String> SearchPTMSCD 	= new ArrayList<String>();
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
	private static Object[][] ShippingCompanyMstRt(ArrayList<String> SearchUseShippingCompanyCd){
		ArrayList<String> SearchShippingCompanyCd = SearchUseShippingCompanyCd;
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
	private static Object[][] UserMstRt(ArrayList<String> SearchUseUserCd){
		ArrayList<String> SearchWHCD = new ArrayList<String>();
		ArrayList<String> SearchShippingCompanyCd = new ArrayList<String>();
		ArrayList<String> SearchAuthorityFG = new ArrayList<String>();
		ArrayList<String> SearchUserCd = SearchUseUserCd;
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
	
	private static void ErrView(ArrayList<String>ErrMsg) {
		//必要フォルダを生成する
		String FLD_PATH = A00000_Main.MainFLD+"\\MstControl";
		B100_FolderCheck.FLD_CHECK(FLD_PATH);
		FLD_PATH = A00000_Main.MainFLD+"\\MstControl\\MyDriverMst";
		B100_FolderCheck.FLD_CHECK(FLD_PATH);
		FLD_PATH = A00000_Main.MainFLD+"\\MstControl\\MyDriverMst\\Err";
		B100_FolderCheck.FLD_CHECK(FLD_PATH);
		FLD_PATH = A00000_Main.MainFLD+"\\MstControl\\MyDriverMst\\BK";
		B100_FolderCheck.FLD_CHECK(FLD_PATH);
		
		//ファイルに出力
		
		String NowDTM=B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1].replace(" ", "").replace("/", "").replace(":", "");
		
		FLD_PATH = A00000_Main.MainFLD+"\\MstControl\\MyDriverMst\\Err";
		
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