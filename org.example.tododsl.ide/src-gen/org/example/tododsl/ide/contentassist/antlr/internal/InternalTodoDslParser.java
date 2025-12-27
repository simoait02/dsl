package org.example.tododsl.ide.contentassist.antlr.internal;

import java.io.InputStream;
import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.ide.editor.contentassist.antlr.internal.AbstractInternalContentAssistParser;
import org.eclipse.xtext.ide.editor.contentassist.antlr.internal.DFA;
import org.example.tododsl.services.TodoDslGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalTodoDslParser extends AbstractInternalContentAssistParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_ID", "RULE_STRING", "RULE_BOOLEAN", "RULE_INT", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'URGENT'", "'MOYEN'", "'BAS'", "'NORMAL'", "'todo'", "'{'", "'}'", "'category'", "'task'", "';'", "'completed'", "'='", "'priority'", "'tag'", "'due'", "'-'", "'.'"
    };
    public static final int RULE_BOOLEAN=6;
    public static final int RULE_STRING=5;
    public static final int RULE_SL_COMMENT=9;
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__16=16;
    public static final int T__17=17;
    public static final int T__18=18;
    public static final int T__12=12;
    public static final int T__13=13;
    public static final int T__14=14;
    public static final int EOF=-1;
    public static final int RULE_ID=4;
    public static final int RULE_WS=10;
    public static final int RULE_ANY_OTHER=11;
    public static final int T__26=26;
    public static final int T__27=27;
    public static final int T__28=28;
    public static final int RULE_INT=7;
    public static final int T__22=22;
    public static final int RULE_ML_COMMENT=8;
    public static final int T__23=23;
    public static final int T__24=24;
    public static final int T__25=25;
    public static final int T__20=20;
    public static final int T__21=21;

    // delegates
    // delegators


        public InternalTodoDslParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public InternalTodoDslParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return InternalTodoDslParser.tokenNames; }
    public String getGrammarFileName() { return "InternalTodoDsl.g"; }


    	private TodoDslGrammarAccess grammarAccess;

    	public void setGrammarAccess(TodoDslGrammarAccess grammarAccess) {
    		this.grammarAccess = grammarAccess;
    	}

    	@Override
    	protected Grammar getGrammar() {
    		return grammarAccess.getGrammar();
    	}

    	@Override
    	protected String getValueForTokenName(String tokenName) {
    		return tokenName;
    	}



    // $ANTLR start "entryRuleTodoDocument"
    // InternalTodoDsl.g:53:1: entryRuleTodoDocument : ruleTodoDocument EOF ;
    public final void entryRuleTodoDocument() throws RecognitionException {
        try {
            // InternalTodoDsl.g:54:1: ( ruleTodoDocument EOF )
            // InternalTodoDsl.g:55:1: ruleTodoDocument EOF
            {
             before(grammarAccess.getTodoDocumentRule()); 
            pushFollow(FOLLOW_1);
            ruleTodoDocument();

            state._fsp--;

             after(grammarAccess.getTodoDocumentRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleTodoDocument"


    // $ANTLR start "ruleTodoDocument"
    // InternalTodoDsl.g:62:1: ruleTodoDocument : ( ( rule__TodoDocument__Group__0 ) ) ;
    public final void ruleTodoDocument() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:66:2: ( ( ( rule__TodoDocument__Group__0 ) ) )
            // InternalTodoDsl.g:67:2: ( ( rule__TodoDocument__Group__0 ) )
            {
            // InternalTodoDsl.g:67:2: ( ( rule__TodoDocument__Group__0 ) )
            // InternalTodoDsl.g:68:3: ( rule__TodoDocument__Group__0 )
            {
             before(grammarAccess.getTodoDocumentAccess().getGroup()); 
            // InternalTodoDsl.g:69:3: ( rule__TodoDocument__Group__0 )
            // InternalTodoDsl.g:69:4: rule__TodoDocument__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__TodoDocument__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getTodoDocumentAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleTodoDocument"


    // $ANTLR start "entryRuleCategory"
    // InternalTodoDsl.g:78:1: entryRuleCategory : ruleCategory EOF ;
    public final void entryRuleCategory() throws RecognitionException {
        try {
            // InternalTodoDsl.g:79:1: ( ruleCategory EOF )
            // InternalTodoDsl.g:80:1: ruleCategory EOF
            {
             before(grammarAccess.getCategoryRule()); 
            pushFollow(FOLLOW_1);
            ruleCategory();

            state._fsp--;

             after(grammarAccess.getCategoryRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleCategory"


    // $ANTLR start "ruleCategory"
    // InternalTodoDsl.g:87:1: ruleCategory : ( ( rule__Category__Group__0 ) ) ;
    public final void ruleCategory() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:91:2: ( ( ( rule__Category__Group__0 ) ) )
            // InternalTodoDsl.g:92:2: ( ( rule__Category__Group__0 ) )
            {
            // InternalTodoDsl.g:92:2: ( ( rule__Category__Group__0 ) )
            // InternalTodoDsl.g:93:3: ( rule__Category__Group__0 )
            {
             before(grammarAccess.getCategoryAccess().getGroup()); 
            // InternalTodoDsl.g:94:3: ( rule__Category__Group__0 )
            // InternalTodoDsl.g:94:4: rule__Category__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Category__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getCategoryAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleCategory"


    // $ANTLR start "entryRuleTask"
    // InternalTodoDsl.g:103:1: entryRuleTask : ruleTask EOF ;
    public final void entryRuleTask() throws RecognitionException {
        try {
            // InternalTodoDsl.g:104:1: ( ruleTask EOF )
            // InternalTodoDsl.g:105:1: ruleTask EOF
            {
             before(grammarAccess.getTaskRule()); 
            pushFollow(FOLLOW_1);
            ruleTask();

            state._fsp--;

             after(grammarAccess.getTaskRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleTask"


    // $ANTLR start "ruleTask"
    // InternalTodoDsl.g:112:1: ruleTask : ( ( rule__Task__Group__0 ) ) ;
    public final void ruleTask() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:116:2: ( ( ( rule__Task__Group__0 ) ) )
            // InternalTodoDsl.g:117:2: ( ( rule__Task__Group__0 ) )
            {
            // InternalTodoDsl.g:117:2: ( ( rule__Task__Group__0 ) )
            // InternalTodoDsl.g:118:3: ( rule__Task__Group__0 )
            {
             before(grammarAccess.getTaskAccess().getGroup()); 
            // InternalTodoDsl.g:119:3: ( rule__Task__Group__0 )
            // InternalTodoDsl.g:119:4: rule__Task__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Task__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getTaskAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleTask"


    // $ANTLR start "entryRuleTag"
    // InternalTodoDsl.g:128:1: entryRuleTag : ruleTag EOF ;
    public final void entryRuleTag() throws RecognitionException {
        try {
            // InternalTodoDsl.g:129:1: ( ruleTag EOF )
            // InternalTodoDsl.g:130:1: ruleTag EOF
            {
             before(grammarAccess.getTagRule()); 
            pushFollow(FOLLOW_1);
            ruleTag();

            state._fsp--;

             after(grammarAccess.getTagRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleTag"


    // $ANTLR start "ruleTag"
    // InternalTodoDsl.g:137:1: ruleTag : ( ( rule__Tag__NameAssignment ) ) ;
    public final void ruleTag() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:141:2: ( ( ( rule__Tag__NameAssignment ) ) )
            // InternalTodoDsl.g:142:2: ( ( rule__Tag__NameAssignment ) )
            {
            // InternalTodoDsl.g:142:2: ( ( rule__Tag__NameAssignment ) )
            // InternalTodoDsl.g:143:3: ( rule__Tag__NameAssignment )
            {
             before(grammarAccess.getTagAccess().getNameAssignment()); 
            // InternalTodoDsl.g:144:3: ( rule__Tag__NameAssignment )
            // InternalTodoDsl.g:144:4: rule__Tag__NameAssignment
            {
            pushFollow(FOLLOW_2);
            rule__Tag__NameAssignment();

            state._fsp--;


            }

             after(grammarAccess.getTagAccess().getNameAssignment()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleTag"


    // $ANTLR start "entryRuleDueDate"
    // InternalTodoDsl.g:153:1: entryRuleDueDate : ruleDueDate EOF ;
    public final void entryRuleDueDate() throws RecognitionException {
        try {
            // InternalTodoDsl.g:154:1: ( ruleDueDate EOF )
            // InternalTodoDsl.g:155:1: ruleDueDate EOF
            {
             before(grammarAccess.getDueDateRule()); 
            pushFollow(FOLLOW_1);
            ruleDueDate();

            state._fsp--;

             after(grammarAccess.getDueDateRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleDueDate"


    // $ANTLR start "ruleDueDate"
    // InternalTodoDsl.g:162:1: ruleDueDate : ( ( rule__DueDate__Group__0 ) ) ;
    public final void ruleDueDate() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:166:2: ( ( ( rule__DueDate__Group__0 ) ) )
            // InternalTodoDsl.g:167:2: ( ( rule__DueDate__Group__0 ) )
            {
            // InternalTodoDsl.g:167:2: ( ( rule__DueDate__Group__0 ) )
            // InternalTodoDsl.g:168:3: ( rule__DueDate__Group__0 )
            {
             before(grammarAccess.getDueDateAccess().getGroup()); 
            // InternalTodoDsl.g:169:3: ( rule__DueDate__Group__0 )
            // InternalTodoDsl.g:169:4: rule__DueDate__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__DueDate__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getDueDateAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleDueDate"


    // $ANTLR start "entryRuleQualifiedName"
    // InternalTodoDsl.g:178:1: entryRuleQualifiedName : ruleQualifiedName EOF ;
    public final void entryRuleQualifiedName() throws RecognitionException {
        try {
            // InternalTodoDsl.g:179:1: ( ruleQualifiedName EOF )
            // InternalTodoDsl.g:180:1: ruleQualifiedName EOF
            {
             before(grammarAccess.getQualifiedNameRule()); 
            pushFollow(FOLLOW_1);
            ruleQualifiedName();

            state._fsp--;

             after(grammarAccess.getQualifiedNameRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleQualifiedName"


    // $ANTLR start "ruleQualifiedName"
    // InternalTodoDsl.g:187:1: ruleQualifiedName : ( ( rule__QualifiedName__Group__0 ) ) ;
    public final void ruleQualifiedName() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:191:2: ( ( ( rule__QualifiedName__Group__0 ) ) )
            // InternalTodoDsl.g:192:2: ( ( rule__QualifiedName__Group__0 ) )
            {
            // InternalTodoDsl.g:192:2: ( ( rule__QualifiedName__Group__0 ) )
            // InternalTodoDsl.g:193:3: ( rule__QualifiedName__Group__0 )
            {
             before(grammarAccess.getQualifiedNameAccess().getGroup()); 
            // InternalTodoDsl.g:194:3: ( rule__QualifiedName__Group__0 )
            // InternalTodoDsl.g:194:4: rule__QualifiedName__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__QualifiedName__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getQualifiedNameAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleQualifiedName"


    // $ANTLR start "rulePriority"
    // InternalTodoDsl.g:203:1: rulePriority : ( ( rule__Priority__Alternatives ) ) ;
    public final void rulePriority() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:207:1: ( ( ( rule__Priority__Alternatives ) ) )
            // InternalTodoDsl.g:208:2: ( ( rule__Priority__Alternatives ) )
            {
            // InternalTodoDsl.g:208:2: ( ( rule__Priority__Alternatives ) )
            // InternalTodoDsl.g:209:3: ( rule__Priority__Alternatives )
            {
             before(grammarAccess.getPriorityAccess().getAlternatives()); 
            // InternalTodoDsl.g:210:3: ( rule__Priority__Alternatives )
            // InternalTodoDsl.g:210:4: rule__Priority__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__Priority__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getPriorityAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rulePriority"


    // $ANTLR start "rule__Priority__Alternatives"
    // InternalTodoDsl.g:218:1: rule__Priority__Alternatives : ( ( ( 'URGENT' ) ) | ( ( 'MOYEN' ) ) | ( ( 'BAS' ) ) | ( ( 'NORMAL' ) ) );
    public final void rule__Priority__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:222:1: ( ( ( 'URGENT' ) ) | ( ( 'MOYEN' ) ) | ( ( 'BAS' ) ) | ( ( 'NORMAL' ) ) )
            int alt1=4;
            switch ( input.LA(1) ) {
            case 12:
                {
                alt1=1;
                }
                break;
            case 13:
                {
                alt1=2;
                }
                break;
            case 14:
                {
                alt1=3;
                }
                break;
            case 15:
                {
                alt1=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 1, 0, input);

                throw nvae;
            }

            switch (alt1) {
                case 1 :
                    // InternalTodoDsl.g:223:2: ( ( 'URGENT' ) )
                    {
                    // InternalTodoDsl.g:223:2: ( ( 'URGENT' ) )
                    // InternalTodoDsl.g:224:3: ( 'URGENT' )
                    {
                     before(grammarAccess.getPriorityAccess().getURGENTEnumLiteralDeclaration_0()); 
                    // InternalTodoDsl.g:225:3: ( 'URGENT' )
                    // InternalTodoDsl.g:225:4: 'URGENT'
                    {
                    match(input,12,FOLLOW_2); 

                    }

                     after(grammarAccess.getPriorityAccess().getURGENTEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalTodoDsl.g:229:2: ( ( 'MOYEN' ) )
                    {
                    // InternalTodoDsl.g:229:2: ( ( 'MOYEN' ) )
                    // InternalTodoDsl.g:230:3: ( 'MOYEN' )
                    {
                     before(grammarAccess.getPriorityAccess().getMOYENEnumLiteralDeclaration_1()); 
                    // InternalTodoDsl.g:231:3: ( 'MOYEN' )
                    // InternalTodoDsl.g:231:4: 'MOYEN'
                    {
                    match(input,13,FOLLOW_2); 

                    }

                     after(grammarAccess.getPriorityAccess().getMOYENEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalTodoDsl.g:235:2: ( ( 'BAS' ) )
                    {
                    // InternalTodoDsl.g:235:2: ( ( 'BAS' ) )
                    // InternalTodoDsl.g:236:3: ( 'BAS' )
                    {
                     before(grammarAccess.getPriorityAccess().getBASEnumLiteralDeclaration_2()); 
                    // InternalTodoDsl.g:237:3: ( 'BAS' )
                    // InternalTodoDsl.g:237:4: 'BAS'
                    {
                    match(input,14,FOLLOW_2); 

                    }

                     after(grammarAccess.getPriorityAccess().getBASEnumLiteralDeclaration_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalTodoDsl.g:241:2: ( ( 'NORMAL' ) )
                    {
                    // InternalTodoDsl.g:241:2: ( ( 'NORMAL' ) )
                    // InternalTodoDsl.g:242:3: ( 'NORMAL' )
                    {
                     before(grammarAccess.getPriorityAccess().getNORMALEnumLiteralDeclaration_3()); 
                    // InternalTodoDsl.g:243:3: ( 'NORMAL' )
                    // InternalTodoDsl.g:243:4: 'NORMAL'
                    {
                    match(input,15,FOLLOW_2); 

                    }

                     after(grammarAccess.getPriorityAccess().getNORMALEnumLiteralDeclaration_3()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Priority__Alternatives"


    // $ANTLR start "rule__TodoDocument__Group__0"
    // InternalTodoDsl.g:251:1: rule__TodoDocument__Group__0 : rule__TodoDocument__Group__0__Impl rule__TodoDocument__Group__1 ;
    public final void rule__TodoDocument__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:255:1: ( rule__TodoDocument__Group__0__Impl rule__TodoDocument__Group__1 )
            // InternalTodoDsl.g:256:2: rule__TodoDocument__Group__0__Impl rule__TodoDocument__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__TodoDocument__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__TodoDocument__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TodoDocument__Group__0"


    // $ANTLR start "rule__TodoDocument__Group__0__Impl"
    // InternalTodoDsl.g:263:1: rule__TodoDocument__Group__0__Impl : ( 'todo' ) ;
    public final void rule__TodoDocument__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:267:1: ( ( 'todo' ) )
            // InternalTodoDsl.g:268:1: ( 'todo' )
            {
            // InternalTodoDsl.g:268:1: ( 'todo' )
            // InternalTodoDsl.g:269:2: 'todo'
            {
             before(grammarAccess.getTodoDocumentAccess().getTodoKeyword_0()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getTodoDocumentAccess().getTodoKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TodoDocument__Group__0__Impl"


    // $ANTLR start "rule__TodoDocument__Group__1"
    // InternalTodoDsl.g:278:1: rule__TodoDocument__Group__1 : rule__TodoDocument__Group__1__Impl rule__TodoDocument__Group__2 ;
    public final void rule__TodoDocument__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:282:1: ( rule__TodoDocument__Group__1__Impl rule__TodoDocument__Group__2 )
            // InternalTodoDsl.g:283:2: rule__TodoDocument__Group__1__Impl rule__TodoDocument__Group__2
            {
            pushFollow(FOLLOW_4);
            rule__TodoDocument__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__TodoDocument__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TodoDocument__Group__1"


    // $ANTLR start "rule__TodoDocument__Group__1__Impl"
    // InternalTodoDsl.g:290:1: rule__TodoDocument__Group__1__Impl : ( ( rule__TodoDocument__NameAssignment_1 ) ) ;
    public final void rule__TodoDocument__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:294:1: ( ( ( rule__TodoDocument__NameAssignment_1 ) ) )
            // InternalTodoDsl.g:295:1: ( ( rule__TodoDocument__NameAssignment_1 ) )
            {
            // InternalTodoDsl.g:295:1: ( ( rule__TodoDocument__NameAssignment_1 ) )
            // InternalTodoDsl.g:296:2: ( rule__TodoDocument__NameAssignment_1 )
            {
             before(grammarAccess.getTodoDocumentAccess().getNameAssignment_1()); 
            // InternalTodoDsl.g:297:2: ( rule__TodoDocument__NameAssignment_1 )
            // InternalTodoDsl.g:297:3: rule__TodoDocument__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__TodoDocument__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getTodoDocumentAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TodoDocument__Group__1__Impl"


    // $ANTLR start "rule__TodoDocument__Group__2"
    // InternalTodoDsl.g:305:1: rule__TodoDocument__Group__2 : rule__TodoDocument__Group__2__Impl rule__TodoDocument__Group__3 ;
    public final void rule__TodoDocument__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:309:1: ( rule__TodoDocument__Group__2__Impl rule__TodoDocument__Group__3 )
            // InternalTodoDsl.g:310:2: rule__TodoDocument__Group__2__Impl rule__TodoDocument__Group__3
            {
            pushFollow(FOLLOW_5);
            rule__TodoDocument__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__TodoDocument__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TodoDocument__Group__2"


    // $ANTLR start "rule__TodoDocument__Group__2__Impl"
    // InternalTodoDsl.g:317:1: rule__TodoDocument__Group__2__Impl : ( '{' ) ;
    public final void rule__TodoDocument__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:321:1: ( ( '{' ) )
            // InternalTodoDsl.g:322:1: ( '{' )
            {
            // InternalTodoDsl.g:322:1: ( '{' )
            // InternalTodoDsl.g:323:2: '{'
            {
             before(grammarAccess.getTodoDocumentAccess().getLeftCurlyBracketKeyword_2()); 
            match(input,17,FOLLOW_2); 
             after(grammarAccess.getTodoDocumentAccess().getLeftCurlyBracketKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TodoDocument__Group__2__Impl"


    // $ANTLR start "rule__TodoDocument__Group__3"
    // InternalTodoDsl.g:332:1: rule__TodoDocument__Group__3 : rule__TodoDocument__Group__3__Impl rule__TodoDocument__Group__4 ;
    public final void rule__TodoDocument__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:336:1: ( rule__TodoDocument__Group__3__Impl rule__TodoDocument__Group__4 )
            // InternalTodoDsl.g:337:2: rule__TodoDocument__Group__3__Impl rule__TodoDocument__Group__4
            {
            pushFollow(FOLLOW_5);
            rule__TodoDocument__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__TodoDocument__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TodoDocument__Group__3"


    // $ANTLR start "rule__TodoDocument__Group__3__Impl"
    // InternalTodoDsl.g:344:1: rule__TodoDocument__Group__3__Impl : ( ( rule__TodoDocument__CategoriesAssignment_3 )* ) ;
    public final void rule__TodoDocument__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:348:1: ( ( ( rule__TodoDocument__CategoriesAssignment_3 )* ) )
            // InternalTodoDsl.g:349:1: ( ( rule__TodoDocument__CategoriesAssignment_3 )* )
            {
            // InternalTodoDsl.g:349:1: ( ( rule__TodoDocument__CategoriesAssignment_3 )* )
            // InternalTodoDsl.g:350:2: ( rule__TodoDocument__CategoriesAssignment_3 )*
            {
             before(grammarAccess.getTodoDocumentAccess().getCategoriesAssignment_3()); 
            // InternalTodoDsl.g:351:2: ( rule__TodoDocument__CategoriesAssignment_3 )*
            loop2:
            do {
                int alt2=2;
                int LA2_0 = input.LA(1);

                if ( (LA2_0==19) ) {
                    alt2=1;
                }


                switch (alt2) {
            	case 1 :
            	    // InternalTodoDsl.g:351:3: rule__TodoDocument__CategoriesAssignment_3
            	    {
            	    pushFollow(FOLLOW_6);
            	    rule__TodoDocument__CategoriesAssignment_3();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop2;
                }
            } while (true);

             after(grammarAccess.getTodoDocumentAccess().getCategoriesAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TodoDocument__Group__3__Impl"


    // $ANTLR start "rule__TodoDocument__Group__4"
    // InternalTodoDsl.g:359:1: rule__TodoDocument__Group__4 : rule__TodoDocument__Group__4__Impl rule__TodoDocument__Group__5 ;
    public final void rule__TodoDocument__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:363:1: ( rule__TodoDocument__Group__4__Impl rule__TodoDocument__Group__5 )
            // InternalTodoDsl.g:364:2: rule__TodoDocument__Group__4__Impl rule__TodoDocument__Group__5
            {
            pushFollow(FOLLOW_5);
            rule__TodoDocument__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__TodoDocument__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TodoDocument__Group__4"


    // $ANTLR start "rule__TodoDocument__Group__4__Impl"
    // InternalTodoDsl.g:371:1: rule__TodoDocument__Group__4__Impl : ( ( rule__TodoDocument__TasksAssignment_4 )* ) ;
    public final void rule__TodoDocument__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:375:1: ( ( ( rule__TodoDocument__TasksAssignment_4 )* ) )
            // InternalTodoDsl.g:376:1: ( ( rule__TodoDocument__TasksAssignment_4 )* )
            {
            // InternalTodoDsl.g:376:1: ( ( rule__TodoDocument__TasksAssignment_4 )* )
            // InternalTodoDsl.g:377:2: ( rule__TodoDocument__TasksAssignment_4 )*
            {
             before(grammarAccess.getTodoDocumentAccess().getTasksAssignment_4()); 
            // InternalTodoDsl.g:378:2: ( rule__TodoDocument__TasksAssignment_4 )*
            loop3:
            do {
                int alt3=2;
                int LA3_0 = input.LA(1);

                if ( (LA3_0==20) ) {
                    alt3=1;
                }


                switch (alt3) {
            	case 1 :
            	    // InternalTodoDsl.g:378:3: rule__TodoDocument__TasksAssignment_4
            	    {
            	    pushFollow(FOLLOW_7);
            	    rule__TodoDocument__TasksAssignment_4();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop3;
                }
            } while (true);

             after(grammarAccess.getTodoDocumentAccess().getTasksAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TodoDocument__Group__4__Impl"


    // $ANTLR start "rule__TodoDocument__Group__5"
    // InternalTodoDsl.g:386:1: rule__TodoDocument__Group__5 : rule__TodoDocument__Group__5__Impl ;
    public final void rule__TodoDocument__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:390:1: ( rule__TodoDocument__Group__5__Impl )
            // InternalTodoDsl.g:391:2: rule__TodoDocument__Group__5__Impl
            {
            pushFollow(FOLLOW_2);
            rule__TodoDocument__Group__5__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TodoDocument__Group__5"


    // $ANTLR start "rule__TodoDocument__Group__5__Impl"
    // InternalTodoDsl.g:397:1: rule__TodoDocument__Group__5__Impl : ( '}' ) ;
    public final void rule__TodoDocument__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:401:1: ( ( '}' ) )
            // InternalTodoDsl.g:402:1: ( '}' )
            {
            // InternalTodoDsl.g:402:1: ( '}' )
            // InternalTodoDsl.g:403:2: '}'
            {
             before(grammarAccess.getTodoDocumentAccess().getRightCurlyBracketKeyword_5()); 
            match(input,18,FOLLOW_2); 
             after(grammarAccess.getTodoDocumentAccess().getRightCurlyBracketKeyword_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TodoDocument__Group__5__Impl"


    // $ANTLR start "rule__Category__Group__0"
    // InternalTodoDsl.g:413:1: rule__Category__Group__0 : rule__Category__Group__0__Impl rule__Category__Group__1 ;
    public final void rule__Category__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:417:1: ( rule__Category__Group__0__Impl rule__Category__Group__1 )
            // InternalTodoDsl.g:418:2: rule__Category__Group__0__Impl rule__Category__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__Category__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Category__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Category__Group__0"


    // $ANTLR start "rule__Category__Group__0__Impl"
    // InternalTodoDsl.g:425:1: rule__Category__Group__0__Impl : ( 'category' ) ;
    public final void rule__Category__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:429:1: ( ( 'category' ) )
            // InternalTodoDsl.g:430:1: ( 'category' )
            {
            // InternalTodoDsl.g:430:1: ( 'category' )
            // InternalTodoDsl.g:431:2: 'category'
            {
             before(grammarAccess.getCategoryAccess().getCategoryKeyword_0()); 
            match(input,19,FOLLOW_2); 
             after(grammarAccess.getCategoryAccess().getCategoryKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Category__Group__0__Impl"


    // $ANTLR start "rule__Category__Group__1"
    // InternalTodoDsl.g:440:1: rule__Category__Group__1 : rule__Category__Group__1__Impl rule__Category__Group__2 ;
    public final void rule__Category__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:444:1: ( rule__Category__Group__1__Impl rule__Category__Group__2 )
            // InternalTodoDsl.g:445:2: rule__Category__Group__1__Impl rule__Category__Group__2
            {
            pushFollow(FOLLOW_4);
            rule__Category__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Category__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Category__Group__1"


    // $ANTLR start "rule__Category__Group__1__Impl"
    // InternalTodoDsl.g:452:1: rule__Category__Group__1__Impl : ( ( rule__Category__NameAssignment_1 ) ) ;
    public final void rule__Category__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:456:1: ( ( ( rule__Category__NameAssignment_1 ) ) )
            // InternalTodoDsl.g:457:1: ( ( rule__Category__NameAssignment_1 ) )
            {
            // InternalTodoDsl.g:457:1: ( ( rule__Category__NameAssignment_1 ) )
            // InternalTodoDsl.g:458:2: ( rule__Category__NameAssignment_1 )
            {
             before(grammarAccess.getCategoryAccess().getNameAssignment_1()); 
            // InternalTodoDsl.g:459:2: ( rule__Category__NameAssignment_1 )
            // InternalTodoDsl.g:459:3: rule__Category__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Category__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getCategoryAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Category__Group__1__Impl"


    // $ANTLR start "rule__Category__Group__2"
    // InternalTodoDsl.g:467:1: rule__Category__Group__2 : rule__Category__Group__2__Impl rule__Category__Group__3 ;
    public final void rule__Category__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:471:1: ( rule__Category__Group__2__Impl rule__Category__Group__3 )
            // InternalTodoDsl.g:472:2: rule__Category__Group__2__Impl rule__Category__Group__3
            {
            pushFollow(FOLLOW_8);
            rule__Category__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Category__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Category__Group__2"


    // $ANTLR start "rule__Category__Group__2__Impl"
    // InternalTodoDsl.g:479:1: rule__Category__Group__2__Impl : ( '{' ) ;
    public final void rule__Category__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:483:1: ( ( '{' ) )
            // InternalTodoDsl.g:484:1: ( '{' )
            {
            // InternalTodoDsl.g:484:1: ( '{' )
            // InternalTodoDsl.g:485:2: '{'
            {
             before(grammarAccess.getCategoryAccess().getLeftCurlyBracketKeyword_2()); 
            match(input,17,FOLLOW_2); 
             after(grammarAccess.getCategoryAccess().getLeftCurlyBracketKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Category__Group__2__Impl"


    // $ANTLR start "rule__Category__Group__3"
    // InternalTodoDsl.g:494:1: rule__Category__Group__3 : rule__Category__Group__3__Impl rule__Category__Group__4 ;
    public final void rule__Category__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:498:1: ( rule__Category__Group__3__Impl rule__Category__Group__4 )
            // InternalTodoDsl.g:499:2: rule__Category__Group__3__Impl rule__Category__Group__4
            {
            pushFollow(FOLLOW_8);
            rule__Category__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Category__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Category__Group__3"


    // $ANTLR start "rule__Category__Group__3__Impl"
    // InternalTodoDsl.g:506:1: rule__Category__Group__3__Impl : ( ( rule__Category__TasksAssignment_3 )* ) ;
    public final void rule__Category__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:510:1: ( ( ( rule__Category__TasksAssignment_3 )* ) )
            // InternalTodoDsl.g:511:1: ( ( rule__Category__TasksAssignment_3 )* )
            {
            // InternalTodoDsl.g:511:1: ( ( rule__Category__TasksAssignment_3 )* )
            // InternalTodoDsl.g:512:2: ( rule__Category__TasksAssignment_3 )*
            {
             before(grammarAccess.getCategoryAccess().getTasksAssignment_3()); 
            // InternalTodoDsl.g:513:2: ( rule__Category__TasksAssignment_3 )*
            loop4:
            do {
                int alt4=2;
                int LA4_0 = input.LA(1);

                if ( (LA4_0==20) ) {
                    alt4=1;
                }


                switch (alt4) {
            	case 1 :
            	    // InternalTodoDsl.g:513:3: rule__Category__TasksAssignment_3
            	    {
            	    pushFollow(FOLLOW_7);
            	    rule__Category__TasksAssignment_3();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop4;
                }
            } while (true);

             after(grammarAccess.getCategoryAccess().getTasksAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Category__Group__3__Impl"


    // $ANTLR start "rule__Category__Group__4"
    // InternalTodoDsl.g:521:1: rule__Category__Group__4 : rule__Category__Group__4__Impl ;
    public final void rule__Category__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:525:1: ( rule__Category__Group__4__Impl )
            // InternalTodoDsl.g:526:2: rule__Category__Group__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Category__Group__4__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Category__Group__4"


    // $ANTLR start "rule__Category__Group__4__Impl"
    // InternalTodoDsl.g:532:1: rule__Category__Group__4__Impl : ( '}' ) ;
    public final void rule__Category__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:536:1: ( ( '}' ) )
            // InternalTodoDsl.g:537:1: ( '}' )
            {
            // InternalTodoDsl.g:537:1: ( '}' )
            // InternalTodoDsl.g:538:2: '}'
            {
             before(grammarAccess.getCategoryAccess().getRightCurlyBracketKeyword_4()); 
            match(input,18,FOLLOW_2); 
             after(grammarAccess.getCategoryAccess().getRightCurlyBracketKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Category__Group__4__Impl"


    // $ANTLR start "rule__Task__Group__0"
    // InternalTodoDsl.g:548:1: rule__Task__Group__0 : rule__Task__Group__0__Impl rule__Task__Group__1 ;
    public final void rule__Task__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:552:1: ( rule__Task__Group__0__Impl rule__Task__Group__1 )
            // InternalTodoDsl.g:553:2: rule__Task__Group__0__Impl rule__Task__Group__1
            {
            pushFollow(FOLLOW_9);
            rule__Task__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Task__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group__0"


    // $ANTLR start "rule__Task__Group__0__Impl"
    // InternalTodoDsl.g:560:1: rule__Task__Group__0__Impl : ( 'task' ) ;
    public final void rule__Task__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:564:1: ( ( 'task' ) )
            // InternalTodoDsl.g:565:1: ( 'task' )
            {
            // InternalTodoDsl.g:565:1: ( 'task' )
            // InternalTodoDsl.g:566:2: 'task'
            {
             before(grammarAccess.getTaskAccess().getTaskKeyword_0()); 
            match(input,20,FOLLOW_2); 
             after(grammarAccess.getTaskAccess().getTaskKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group__0__Impl"


    // $ANTLR start "rule__Task__Group__1"
    // InternalTodoDsl.g:575:1: rule__Task__Group__1 : rule__Task__Group__1__Impl rule__Task__Group__2 ;
    public final void rule__Task__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:579:1: ( rule__Task__Group__1__Impl rule__Task__Group__2 )
            // InternalTodoDsl.g:580:2: rule__Task__Group__1__Impl rule__Task__Group__2
            {
            pushFollow(FOLLOW_10);
            rule__Task__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Task__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group__1"


    // $ANTLR start "rule__Task__Group__1__Impl"
    // InternalTodoDsl.g:587:1: rule__Task__Group__1__Impl : ( ( rule__Task__DescriptionAssignment_1 ) ) ;
    public final void rule__Task__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:591:1: ( ( ( rule__Task__DescriptionAssignment_1 ) ) )
            // InternalTodoDsl.g:592:1: ( ( rule__Task__DescriptionAssignment_1 ) )
            {
            // InternalTodoDsl.g:592:1: ( ( rule__Task__DescriptionAssignment_1 ) )
            // InternalTodoDsl.g:593:2: ( rule__Task__DescriptionAssignment_1 )
            {
             before(grammarAccess.getTaskAccess().getDescriptionAssignment_1()); 
            // InternalTodoDsl.g:594:2: ( rule__Task__DescriptionAssignment_1 )
            // InternalTodoDsl.g:594:3: rule__Task__DescriptionAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Task__DescriptionAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getTaskAccess().getDescriptionAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group__1__Impl"


    // $ANTLR start "rule__Task__Group__2"
    // InternalTodoDsl.g:602:1: rule__Task__Group__2 : rule__Task__Group__2__Impl rule__Task__Group__3 ;
    public final void rule__Task__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:606:1: ( rule__Task__Group__2__Impl rule__Task__Group__3 )
            // InternalTodoDsl.g:607:2: rule__Task__Group__2__Impl rule__Task__Group__3
            {
            pushFollow(FOLLOW_10);
            rule__Task__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Task__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group__2"


    // $ANTLR start "rule__Task__Group__2__Impl"
    // InternalTodoDsl.g:614:1: rule__Task__Group__2__Impl : ( ( rule__Task__Group_2__0 )? ) ;
    public final void rule__Task__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:618:1: ( ( ( rule__Task__Group_2__0 )? ) )
            // InternalTodoDsl.g:619:1: ( ( rule__Task__Group_2__0 )? )
            {
            // InternalTodoDsl.g:619:1: ( ( rule__Task__Group_2__0 )? )
            // InternalTodoDsl.g:620:2: ( rule__Task__Group_2__0 )?
            {
             before(grammarAccess.getTaskAccess().getGroup_2()); 
            // InternalTodoDsl.g:621:2: ( rule__Task__Group_2__0 )?
            int alt5=2;
            int LA5_0 = input.LA(1);

            if ( (LA5_0==22) ) {
                alt5=1;
            }
            switch (alt5) {
                case 1 :
                    // InternalTodoDsl.g:621:3: rule__Task__Group_2__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Task__Group_2__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getTaskAccess().getGroup_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group__2__Impl"


    // $ANTLR start "rule__Task__Group__3"
    // InternalTodoDsl.g:629:1: rule__Task__Group__3 : rule__Task__Group__3__Impl rule__Task__Group__4 ;
    public final void rule__Task__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:633:1: ( rule__Task__Group__3__Impl rule__Task__Group__4 )
            // InternalTodoDsl.g:634:2: rule__Task__Group__3__Impl rule__Task__Group__4
            {
            pushFollow(FOLLOW_10);
            rule__Task__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Task__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group__3"


    // $ANTLR start "rule__Task__Group__3__Impl"
    // InternalTodoDsl.g:641:1: rule__Task__Group__3__Impl : ( ( rule__Task__Group_3__0 )? ) ;
    public final void rule__Task__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:645:1: ( ( ( rule__Task__Group_3__0 )? ) )
            // InternalTodoDsl.g:646:1: ( ( rule__Task__Group_3__0 )? )
            {
            // InternalTodoDsl.g:646:1: ( ( rule__Task__Group_3__0 )? )
            // InternalTodoDsl.g:647:2: ( rule__Task__Group_3__0 )?
            {
             before(grammarAccess.getTaskAccess().getGroup_3()); 
            // InternalTodoDsl.g:648:2: ( rule__Task__Group_3__0 )?
            int alt6=2;
            int LA6_0 = input.LA(1);

            if ( (LA6_0==24) ) {
                alt6=1;
            }
            switch (alt6) {
                case 1 :
                    // InternalTodoDsl.g:648:3: rule__Task__Group_3__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Task__Group_3__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getTaskAccess().getGroup_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group__3__Impl"


    // $ANTLR start "rule__Task__Group__4"
    // InternalTodoDsl.g:656:1: rule__Task__Group__4 : rule__Task__Group__4__Impl rule__Task__Group__5 ;
    public final void rule__Task__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:660:1: ( rule__Task__Group__4__Impl rule__Task__Group__5 )
            // InternalTodoDsl.g:661:2: rule__Task__Group__4__Impl rule__Task__Group__5
            {
            pushFollow(FOLLOW_10);
            rule__Task__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Task__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group__4"


    // $ANTLR start "rule__Task__Group__4__Impl"
    // InternalTodoDsl.g:668:1: rule__Task__Group__4__Impl : ( ( rule__Task__Group_4__0 )? ) ;
    public final void rule__Task__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:672:1: ( ( ( rule__Task__Group_4__0 )? ) )
            // InternalTodoDsl.g:673:1: ( ( rule__Task__Group_4__0 )? )
            {
            // InternalTodoDsl.g:673:1: ( ( rule__Task__Group_4__0 )? )
            // InternalTodoDsl.g:674:2: ( rule__Task__Group_4__0 )?
            {
             before(grammarAccess.getTaskAccess().getGroup_4()); 
            // InternalTodoDsl.g:675:2: ( rule__Task__Group_4__0 )?
            int alt7=2;
            int LA7_0 = input.LA(1);

            if ( (LA7_0==25) ) {
                alt7=1;
            }
            switch (alt7) {
                case 1 :
                    // InternalTodoDsl.g:675:3: rule__Task__Group_4__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Task__Group_4__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getTaskAccess().getGroup_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group__4__Impl"


    // $ANTLR start "rule__Task__Group__5"
    // InternalTodoDsl.g:683:1: rule__Task__Group__5 : rule__Task__Group__5__Impl rule__Task__Group__6 ;
    public final void rule__Task__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:687:1: ( rule__Task__Group__5__Impl rule__Task__Group__6 )
            // InternalTodoDsl.g:688:2: rule__Task__Group__5__Impl rule__Task__Group__6
            {
            pushFollow(FOLLOW_10);
            rule__Task__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Task__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group__5"


    // $ANTLR start "rule__Task__Group__5__Impl"
    // InternalTodoDsl.g:695:1: rule__Task__Group__5__Impl : ( ( rule__Task__Group_5__0 )? ) ;
    public final void rule__Task__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:699:1: ( ( ( rule__Task__Group_5__0 )? ) )
            // InternalTodoDsl.g:700:1: ( ( rule__Task__Group_5__0 )? )
            {
            // InternalTodoDsl.g:700:1: ( ( rule__Task__Group_5__0 )? )
            // InternalTodoDsl.g:701:2: ( rule__Task__Group_5__0 )?
            {
             before(grammarAccess.getTaskAccess().getGroup_5()); 
            // InternalTodoDsl.g:702:2: ( rule__Task__Group_5__0 )?
            int alt8=2;
            int LA8_0 = input.LA(1);

            if ( (LA8_0==26) ) {
                alt8=1;
            }
            switch (alt8) {
                case 1 :
                    // InternalTodoDsl.g:702:3: rule__Task__Group_5__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Task__Group_5__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getTaskAccess().getGroup_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group__5__Impl"


    // $ANTLR start "rule__Task__Group__6"
    // InternalTodoDsl.g:710:1: rule__Task__Group__6 : rule__Task__Group__6__Impl rule__Task__Group__7 ;
    public final void rule__Task__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:714:1: ( rule__Task__Group__6__Impl rule__Task__Group__7 )
            // InternalTodoDsl.g:715:2: rule__Task__Group__6__Impl rule__Task__Group__7
            {
            pushFollow(FOLLOW_10);
            rule__Task__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Task__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group__6"


    // $ANTLR start "rule__Task__Group__6__Impl"
    // InternalTodoDsl.g:722:1: rule__Task__Group__6__Impl : ( ( rule__Task__Group_6__0 )? ) ;
    public final void rule__Task__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:726:1: ( ( ( rule__Task__Group_6__0 )? ) )
            // InternalTodoDsl.g:727:1: ( ( rule__Task__Group_6__0 )? )
            {
            // InternalTodoDsl.g:727:1: ( ( rule__Task__Group_6__0 )? )
            // InternalTodoDsl.g:728:2: ( rule__Task__Group_6__0 )?
            {
             before(grammarAccess.getTaskAccess().getGroup_6()); 
            // InternalTodoDsl.g:729:2: ( rule__Task__Group_6__0 )?
            int alt9=2;
            int LA9_0 = input.LA(1);

            if ( (LA9_0==19) ) {
                alt9=1;
            }
            switch (alt9) {
                case 1 :
                    // InternalTodoDsl.g:729:3: rule__Task__Group_6__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Task__Group_6__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getTaskAccess().getGroup_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group__6__Impl"


    // $ANTLR start "rule__Task__Group__7"
    // InternalTodoDsl.g:737:1: rule__Task__Group__7 : rule__Task__Group__7__Impl ;
    public final void rule__Task__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:741:1: ( rule__Task__Group__7__Impl )
            // InternalTodoDsl.g:742:2: rule__Task__Group__7__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Task__Group__7__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group__7"


    // $ANTLR start "rule__Task__Group__7__Impl"
    // InternalTodoDsl.g:748:1: rule__Task__Group__7__Impl : ( ';' ) ;
    public final void rule__Task__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:752:1: ( ( ';' ) )
            // InternalTodoDsl.g:753:1: ( ';' )
            {
            // InternalTodoDsl.g:753:1: ( ';' )
            // InternalTodoDsl.g:754:2: ';'
            {
             before(grammarAccess.getTaskAccess().getSemicolonKeyword_7()); 
            match(input,21,FOLLOW_2); 
             after(grammarAccess.getTaskAccess().getSemicolonKeyword_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group__7__Impl"


    // $ANTLR start "rule__Task__Group_2__0"
    // InternalTodoDsl.g:764:1: rule__Task__Group_2__0 : rule__Task__Group_2__0__Impl rule__Task__Group_2__1 ;
    public final void rule__Task__Group_2__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:768:1: ( rule__Task__Group_2__0__Impl rule__Task__Group_2__1 )
            // InternalTodoDsl.g:769:2: rule__Task__Group_2__0__Impl rule__Task__Group_2__1
            {
            pushFollow(FOLLOW_11);
            rule__Task__Group_2__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Task__Group_2__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group_2__0"


    // $ANTLR start "rule__Task__Group_2__0__Impl"
    // InternalTodoDsl.g:776:1: rule__Task__Group_2__0__Impl : ( 'completed' ) ;
    public final void rule__Task__Group_2__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:780:1: ( ( 'completed' ) )
            // InternalTodoDsl.g:781:1: ( 'completed' )
            {
            // InternalTodoDsl.g:781:1: ( 'completed' )
            // InternalTodoDsl.g:782:2: 'completed'
            {
             before(grammarAccess.getTaskAccess().getCompletedKeyword_2_0()); 
            match(input,22,FOLLOW_2); 
             after(grammarAccess.getTaskAccess().getCompletedKeyword_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group_2__0__Impl"


    // $ANTLR start "rule__Task__Group_2__1"
    // InternalTodoDsl.g:791:1: rule__Task__Group_2__1 : rule__Task__Group_2__1__Impl rule__Task__Group_2__2 ;
    public final void rule__Task__Group_2__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:795:1: ( rule__Task__Group_2__1__Impl rule__Task__Group_2__2 )
            // InternalTodoDsl.g:796:2: rule__Task__Group_2__1__Impl rule__Task__Group_2__2
            {
            pushFollow(FOLLOW_12);
            rule__Task__Group_2__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Task__Group_2__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group_2__1"


    // $ANTLR start "rule__Task__Group_2__1__Impl"
    // InternalTodoDsl.g:803:1: rule__Task__Group_2__1__Impl : ( '=' ) ;
    public final void rule__Task__Group_2__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:807:1: ( ( '=' ) )
            // InternalTodoDsl.g:808:1: ( '=' )
            {
            // InternalTodoDsl.g:808:1: ( '=' )
            // InternalTodoDsl.g:809:2: '='
            {
             before(grammarAccess.getTaskAccess().getEqualsSignKeyword_2_1()); 
            match(input,23,FOLLOW_2); 
             after(grammarAccess.getTaskAccess().getEqualsSignKeyword_2_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group_2__1__Impl"


    // $ANTLR start "rule__Task__Group_2__2"
    // InternalTodoDsl.g:818:1: rule__Task__Group_2__2 : rule__Task__Group_2__2__Impl ;
    public final void rule__Task__Group_2__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:822:1: ( rule__Task__Group_2__2__Impl )
            // InternalTodoDsl.g:823:2: rule__Task__Group_2__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Task__Group_2__2__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group_2__2"


    // $ANTLR start "rule__Task__Group_2__2__Impl"
    // InternalTodoDsl.g:829:1: rule__Task__Group_2__2__Impl : ( ( rule__Task__CompletedAssignment_2_2 ) ) ;
    public final void rule__Task__Group_2__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:833:1: ( ( ( rule__Task__CompletedAssignment_2_2 ) ) )
            // InternalTodoDsl.g:834:1: ( ( rule__Task__CompletedAssignment_2_2 ) )
            {
            // InternalTodoDsl.g:834:1: ( ( rule__Task__CompletedAssignment_2_2 ) )
            // InternalTodoDsl.g:835:2: ( rule__Task__CompletedAssignment_2_2 )
            {
             before(grammarAccess.getTaskAccess().getCompletedAssignment_2_2()); 
            // InternalTodoDsl.g:836:2: ( rule__Task__CompletedAssignment_2_2 )
            // InternalTodoDsl.g:836:3: rule__Task__CompletedAssignment_2_2
            {
            pushFollow(FOLLOW_2);
            rule__Task__CompletedAssignment_2_2();

            state._fsp--;


            }

             after(grammarAccess.getTaskAccess().getCompletedAssignment_2_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group_2__2__Impl"


    // $ANTLR start "rule__Task__Group_3__0"
    // InternalTodoDsl.g:845:1: rule__Task__Group_3__0 : rule__Task__Group_3__0__Impl rule__Task__Group_3__1 ;
    public final void rule__Task__Group_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:849:1: ( rule__Task__Group_3__0__Impl rule__Task__Group_3__1 )
            // InternalTodoDsl.g:850:2: rule__Task__Group_3__0__Impl rule__Task__Group_3__1
            {
            pushFollow(FOLLOW_11);
            rule__Task__Group_3__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Task__Group_3__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group_3__0"


    // $ANTLR start "rule__Task__Group_3__0__Impl"
    // InternalTodoDsl.g:857:1: rule__Task__Group_3__0__Impl : ( 'priority' ) ;
    public final void rule__Task__Group_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:861:1: ( ( 'priority' ) )
            // InternalTodoDsl.g:862:1: ( 'priority' )
            {
            // InternalTodoDsl.g:862:1: ( 'priority' )
            // InternalTodoDsl.g:863:2: 'priority'
            {
             before(grammarAccess.getTaskAccess().getPriorityKeyword_3_0()); 
            match(input,24,FOLLOW_2); 
             after(grammarAccess.getTaskAccess().getPriorityKeyword_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group_3__0__Impl"


    // $ANTLR start "rule__Task__Group_3__1"
    // InternalTodoDsl.g:872:1: rule__Task__Group_3__1 : rule__Task__Group_3__1__Impl rule__Task__Group_3__2 ;
    public final void rule__Task__Group_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:876:1: ( rule__Task__Group_3__1__Impl rule__Task__Group_3__2 )
            // InternalTodoDsl.g:877:2: rule__Task__Group_3__1__Impl rule__Task__Group_3__2
            {
            pushFollow(FOLLOW_13);
            rule__Task__Group_3__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Task__Group_3__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group_3__1"


    // $ANTLR start "rule__Task__Group_3__1__Impl"
    // InternalTodoDsl.g:884:1: rule__Task__Group_3__1__Impl : ( '=' ) ;
    public final void rule__Task__Group_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:888:1: ( ( '=' ) )
            // InternalTodoDsl.g:889:1: ( '=' )
            {
            // InternalTodoDsl.g:889:1: ( '=' )
            // InternalTodoDsl.g:890:2: '='
            {
             before(grammarAccess.getTaskAccess().getEqualsSignKeyword_3_1()); 
            match(input,23,FOLLOW_2); 
             after(grammarAccess.getTaskAccess().getEqualsSignKeyword_3_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group_3__1__Impl"


    // $ANTLR start "rule__Task__Group_3__2"
    // InternalTodoDsl.g:899:1: rule__Task__Group_3__2 : rule__Task__Group_3__2__Impl ;
    public final void rule__Task__Group_3__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:903:1: ( rule__Task__Group_3__2__Impl )
            // InternalTodoDsl.g:904:2: rule__Task__Group_3__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Task__Group_3__2__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group_3__2"


    // $ANTLR start "rule__Task__Group_3__2__Impl"
    // InternalTodoDsl.g:910:1: rule__Task__Group_3__2__Impl : ( ( rule__Task__PriorityAssignment_3_2 ) ) ;
    public final void rule__Task__Group_3__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:914:1: ( ( ( rule__Task__PriorityAssignment_3_2 ) ) )
            // InternalTodoDsl.g:915:1: ( ( rule__Task__PriorityAssignment_3_2 ) )
            {
            // InternalTodoDsl.g:915:1: ( ( rule__Task__PriorityAssignment_3_2 ) )
            // InternalTodoDsl.g:916:2: ( rule__Task__PriorityAssignment_3_2 )
            {
             before(grammarAccess.getTaskAccess().getPriorityAssignment_3_2()); 
            // InternalTodoDsl.g:917:2: ( rule__Task__PriorityAssignment_3_2 )
            // InternalTodoDsl.g:917:3: rule__Task__PriorityAssignment_3_2
            {
            pushFollow(FOLLOW_2);
            rule__Task__PriorityAssignment_3_2();

            state._fsp--;


            }

             after(grammarAccess.getTaskAccess().getPriorityAssignment_3_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group_3__2__Impl"


    // $ANTLR start "rule__Task__Group_4__0"
    // InternalTodoDsl.g:926:1: rule__Task__Group_4__0 : rule__Task__Group_4__0__Impl rule__Task__Group_4__1 ;
    public final void rule__Task__Group_4__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:930:1: ( rule__Task__Group_4__0__Impl rule__Task__Group_4__1 )
            // InternalTodoDsl.g:931:2: rule__Task__Group_4__0__Impl rule__Task__Group_4__1
            {
            pushFollow(FOLLOW_11);
            rule__Task__Group_4__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Task__Group_4__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group_4__0"


    // $ANTLR start "rule__Task__Group_4__0__Impl"
    // InternalTodoDsl.g:938:1: rule__Task__Group_4__0__Impl : ( 'tag' ) ;
    public final void rule__Task__Group_4__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:942:1: ( ( 'tag' ) )
            // InternalTodoDsl.g:943:1: ( 'tag' )
            {
            // InternalTodoDsl.g:943:1: ( 'tag' )
            // InternalTodoDsl.g:944:2: 'tag'
            {
             before(grammarAccess.getTaskAccess().getTagKeyword_4_0()); 
            match(input,25,FOLLOW_2); 
             after(grammarAccess.getTaskAccess().getTagKeyword_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group_4__0__Impl"


    // $ANTLR start "rule__Task__Group_4__1"
    // InternalTodoDsl.g:953:1: rule__Task__Group_4__1 : rule__Task__Group_4__1__Impl rule__Task__Group_4__2 ;
    public final void rule__Task__Group_4__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:957:1: ( rule__Task__Group_4__1__Impl rule__Task__Group_4__2 )
            // InternalTodoDsl.g:958:2: rule__Task__Group_4__1__Impl rule__Task__Group_4__2
            {
            pushFollow(FOLLOW_3);
            rule__Task__Group_4__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Task__Group_4__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group_4__1"


    // $ANTLR start "rule__Task__Group_4__1__Impl"
    // InternalTodoDsl.g:965:1: rule__Task__Group_4__1__Impl : ( '=' ) ;
    public final void rule__Task__Group_4__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:969:1: ( ( '=' ) )
            // InternalTodoDsl.g:970:1: ( '=' )
            {
            // InternalTodoDsl.g:970:1: ( '=' )
            // InternalTodoDsl.g:971:2: '='
            {
             before(grammarAccess.getTaskAccess().getEqualsSignKeyword_4_1()); 
            match(input,23,FOLLOW_2); 
             after(grammarAccess.getTaskAccess().getEqualsSignKeyword_4_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group_4__1__Impl"


    // $ANTLR start "rule__Task__Group_4__2"
    // InternalTodoDsl.g:980:1: rule__Task__Group_4__2 : rule__Task__Group_4__2__Impl ;
    public final void rule__Task__Group_4__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:984:1: ( rule__Task__Group_4__2__Impl )
            // InternalTodoDsl.g:985:2: rule__Task__Group_4__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Task__Group_4__2__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group_4__2"


    // $ANTLR start "rule__Task__Group_4__2__Impl"
    // InternalTodoDsl.g:991:1: rule__Task__Group_4__2__Impl : ( ( rule__Task__TagAssignment_4_2 ) ) ;
    public final void rule__Task__Group_4__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:995:1: ( ( ( rule__Task__TagAssignment_4_2 ) ) )
            // InternalTodoDsl.g:996:1: ( ( rule__Task__TagAssignment_4_2 ) )
            {
            // InternalTodoDsl.g:996:1: ( ( rule__Task__TagAssignment_4_2 ) )
            // InternalTodoDsl.g:997:2: ( rule__Task__TagAssignment_4_2 )
            {
             before(grammarAccess.getTaskAccess().getTagAssignment_4_2()); 
            // InternalTodoDsl.g:998:2: ( rule__Task__TagAssignment_4_2 )
            // InternalTodoDsl.g:998:3: rule__Task__TagAssignment_4_2
            {
            pushFollow(FOLLOW_2);
            rule__Task__TagAssignment_4_2();

            state._fsp--;


            }

             after(grammarAccess.getTaskAccess().getTagAssignment_4_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group_4__2__Impl"


    // $ANTLR start "rule__Task__Group_5__0"
    // InternalTodoDsl.g:1007:1: rule__Task__Group_5__0 : rule__Task__Group_5__0__Impl rule__Task__Group_5__1 ;
    public final void rule__Task__Group_5__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1011:1: ( rule__Task__Group_5__0__Impl rule__Task__Group_5__1 )
            // InternalTodoDsl.g:1012:2: rule__Task__Group_5__0__Impl rule__Task__Group_5__1
            {
            pushFollow(FOLLOW_11);
            rule__Task__Group_5__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Task__Group_5__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group_5__0"


    // $ANTLR start "rule__Task__Group_5__0__Impl"
    // InternalTodoDsl.g:1019:1: rule__Task__Group_5__0__Impl : ( 'due' ) ;
    public final void rule__Task__Group_5__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1023:1: ( ( 'due' ) )
            // InternalTodoDsl.g:1024:1: ( 'due' )
            {
            // InternalTodoDsl.g:1024:1: ( 'due' )
            // InternalTodoDsl.g:1025:2: 'due'
            {
             before(grammarAccess.getTaskAccess().getDueKeyword_5_0()); 
            match(input,26,FOLLOW_2); 
             after(grammarAccess.getTaskAccess().getDueKeyword_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group_5__0__Impl"


    // $ANTLR start "rule__Task__Group_5__1"
    // InternalTodoDsl.g:1034:1: rule__Task__Group_5__1 : rule__Task__Group_5__1__Impl rule__Task__Group_5__2 ;
    public final void rule__Task__Group_5__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1038:1: ( rule__Task__Group_5__1__Impl rule__Task__Group_5__2 )
            // InternalTodoDsl.g:1039:2: rule__Task__Group_5__1__Impl rule__Task__Group_5__2
            {
            pushFollow(FOLLOW_14);
            rule__Task__Group_5__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Task__Group_5__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group_5__1"


    // $ANTLR start "rule__Task__Group_5__1__Impl"
    // InternalTodoDsl.g:1046:1: rule__Task__Group_5__1__Impl : ( '=' ) ;
    public final void rule__Task__Group_5__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1050:1: ( ( '=' ) )
            // InternalTodoDsl.g:1051:1: ( '=' )
            {
            // InternalTodoDsl.g:1051:1: ( '=' )
            // InternalTodoDsl.g:1052:2: '='
            {
             before(grammarAccess.getTaskAccess().getEqualsSignKeyword_5_1()); 
            match(input,23,FOLLOW_2); 
             after(grammarAccess.getTaskAccess().getEqualsSignKeyword_5_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group_5__1__Impl"


    // $ANTLR start "rule__Task__Group_5__2"
    // InternalTodoDsl.g:1061:1: rule__Task__Group_5__2 : rule__Task__Group_5__2__Impl ;
    public final void rule__Task__Group_5__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1065:1: ( rule__Task__Group_5__2__Impl )
            // InternalTodoDsl.g:1066:2: rule__Task__Group_5__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Task__Group_5__2__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group_5__2"


    // $ANTLR start "rule__Task__Group_5__2__Impl"
    // InternalTodoDsl.g:1072:1: rule__Task__Group_5__2__Impl : ( ( rule__Task__DueDateAssignment_5_2 ) ) ;
    public final void rule__Task__Group_5__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1076:1: ( ( ( rule__Task__DueDateAssignment_5_2 ) ) )
            // InternalTodoDsl.g:1077:1: ( ( rule__Task__DueDateAssignment_5_2 ) )
            {
            // InternalTodoDsl.g:1077:1: ( ( rule__Task__DueDateAssignment_5_2 ) )
            // InternalTodoDsl.g:1078:2: ( rule__Task__DueDateAssignment_5_2 )
            {
             before(grammarAccess.getTaskAccess().getDueDateAssignment_5_2()); 
            // InternalTodoDsl.g:1079:2: ( rule__Task__DueDateAssignment_5_2 )
            // InternalTodoDsl.g:1079:3: rule__Task__DueDateAssignment_5_2
            {
            pushFollow(FOLLOW_2);
            rule__Task__DueDateAssignment_5_2();

            state._fsp--;


            }

             after(grammarAccess.getTaskAccess().getDueDateAssignment_5_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group_5__2__Impl"


    // $ANTLR start "rule__Task__Group_6__0"
    // InternalTodoDsl.g:1088:1: rule__Task__Group_6__0 : rule__Task__Group_6__0__Impl rule__Task__Group_6__1 ;
    public final void rule__Task__Group_6__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1092:1: ( rule__Task__Group_6__0__Impl rule__Task__Group_6__1 )
            // InternalTodoDsl.g:1093:2: rule__Task__Group_6__0__Impl rule__Task__Group_6__1
            {
            pushFollow(FOLLOW_11);
            rule__Task__Group_6__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Task__Group_6__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group_6__0"


    // $ANTLR start "rule__Task__Group_6__0__Impl"
    // InternalTodoDsl.g:1100:1: rule__Task__Group_6__0__Impl : ( 'category' ) ;
    public final void rule__Task__Group_6__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1104:1: ( ( 'category' ) )
            // InternalTodoDsl.g:1105:1: ( 'category' )
            {
            // InternalTodoDsl.g:1105:1: ( 'category' )
            // InternalTodoDsl.g:1106:2: 'category'
            {
             before(grammarAccess.getTaskAccess().getCategoryKeyword_6_0()); 
            match(input,19,FOLLOW_2); 
             after(grammarAccess.getTaskAccess().getCategoryKeyword_6_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group_6__0__Impl"


    // $ANTLR start "rule__Task__Group_6__1"
    // InternalTodoDsl.g:1115:1: rule__Task__Group_6__1 : rule__Task__Group_6__1__Impl rule__Task__Group_6__2 ;
    public final void rule__Task__Group_6__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1119:1: ( rule__Task__Group_6__1__Impl rule__Task__Group_6__2 )
            // InternalTodoDsl.g:1120:2: rule__Task__Group_6__1__Impl rule__Task__Group_6__2
            {
            pushFollow(FOLLOW_3);
            rule__Task__Group_6__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Task__Group_6__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group_6__1"


    // $ANTLR start "rule__Task__Group_6__1__Impl"
    // InternalTodoDsl.g:1127:1: rule__Task__Group_6__1__Impl : ( '=' ) ;
    public final void rule__Task__Group_6__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1131:1: ( ( '=' ) )
            // InternalTodoDsl.g:1132:1: ( '=' )
            {
            // InternalTodoDsl.g:1132:1: ( '=' )
            // InternalTodoDsl.g:1133:2: '='
            {
             before(grammarAccess.getTaskAccess().getEqualsSignKeyword_6_1()); 
            match(input,23,FOLLOW_2); 
             after(grammarAccess.getTaskAccess().getEqualsSignKeyword_6_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group_6__1__Impl"


    // $ANTLR start "rule__Task__Group_6__2"
    // InternalTodoDsl.g:1142:1: rule__Task__Group_6__2 : rule__Task__Group_6__2__Impl ;
    public final void rule__Task__Group_6__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1146:1: ( rule__Task__Group_6__2__Impl )
            // InternalTodoDsl.g:1147:2: rule__Task__Group_6__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Task__Group_6__2__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group_6__2"


    // $ANTLR start "rule__Task__Group_6__2__Impl"
    // InternalTodoDsl.g:1153:1: rule__Task__Group_6__2__Impl : ( ( rule__Task__CategoryAssignment_6_2 ) ) ;
    public final void rule__Task__Group_6__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1157:1: ( ( ( rule__Task__CategoryAssignment_6_2 ) ) )
            // InternalTodoDsl.g:1158:1: ( ( rule__Task__CategoryAssignment_6_2 ) )
            {
            // InternalTodoDsl.g:1158:1: ( ( rule__Task__CategoryAssignment_6_2 ) )
            // InternalTodoDsl.g:1159:2: ( rule__Task__CategoryAssignment_6_2 )
            {
             before(grammarAccess.getTaskAccess().getCategoryAssignment_6_2()); 
            // InternalTodoDsl.g:1160:2: ( rule__Task__CategoryAssignment_6_2 )
            // InternalTodoDsl.g:1160:3: rule__Task__CategoryAssignment_6_2
            {
            pushFollow(FOLLOW_2);
            rule__Task__CategoryAssignment_6_2();

            state._fsp--;


            }

             after(grammarAccess.getTaskAccess().getCategoryAssignment_6_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__Group_6__2__Impl"


    // $ANTLR start "rule__DueDate__Group__0"
    // InternalTodoDsl.g:1169:1: rule__DueDate__Group__0 : rule__DueDate__Group__0__Impl rule__DueDate__Group__1 ;
    public final void rule__DueDate__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1173:1: ( rule__DueDate__Group__0__Impl rule__DueDate__Group__1 )
            // InternalTodoDsl.g:1174:2: rule__DueDate__Group__0__Impl rule__DueDate__Group__1
            {
            pushFollow(FOLLOW_15);
            rule__DueDate__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DueDate__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DueDate__Group__0"


    // $ANTLR start "rule__DueDate__Group__0__Impl"
    // InternalTodoDsl.g:1181:1: rule__DueDate__Group__0__Impl : ( ( rule__DueDate__YearAssignment_0 ) ) ;
    public final void rule__DueDate__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1185:1: ( ( ( rule__DueDate__YearAssignment_0 ) ) )
            // InternalTodoDsl.g:1186:1: ( ( rule__DueDate__YearAssignment_0 ) )
            {
            // InternalTodoDsl.g:1186:1: ( ( rule__DueDate__YearAssignment_0 ) )
            // InternalTodoDsl.g:1187:2: ( rule__DueDate__YearAssignment_0 )
            {
             before(grammarAccess.getDueDateAccess().getYearAssignment_0()); 
            // InternalTodoDsl.g:1188:2: ( rule__DueDate__YearAssignment_0 )
            // InternalTodoDsl.g:1188:3: rule__DueDate__YearAssignment_0
            {
            pushFollow(FOLLOW_2);
            rule__DueDate__YearAssignment_0();

            state._fsp--;


            }

             after(grammarAccess.getDueDateAccess().getYearAssignment_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DueDate__Group__0__Impl"


    // $ANTLR start "rule__DueDate__Group__1"
    // InternalTodoDsl.g:1196:1: rule__DueDate__Group__1 : rule__DueDate__Group__1__Impl rule__DueDate__Group__2 ;
    public final void rule__DueDate__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1200:1: ( rule__DueDate__Group__1__Impl rule__DueDate__Group__2 )
            // InternalTodoDsl.g:1201:2: rule__DueDate__Group__1__Impl rule__DueDate__Group__2
            {
            pushFollow(FOLLOW_14);
            rule__DueDate__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DueDate__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DueDate__Group__1"


    // $ANTLR start "rule__DueDate__Group__1__Impl"
    // InternalTodoDsl.g:1208:1: rule__DueDate__Group__1__Impl : ( '-' ) ;
    public final void rule__DueDate__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1212:1: ( ( '-' ) )
            // InternalTodoDsl.g:1213:1: ( '-' )
            {
            // InternalTodoDsl.g:1213:1: ( '-' )
            // InternalTodoDsl.g:1214:2: '-'
            {
             before(grammarAccess.getDueDateAccess().getHyphenMinusKeyword_1()); 
            match(input,27,FOLLOW_2); 
             after(grammarAccess.getDueDateAccess().getHyphenMinusKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DueDate__Group__1__Impl"


    // $ANTLR start "rule__DueDate__Group__2"
    // InternalTodoDsl.g:1223:1: rule__DueDate__Group__2 : rule__DueDate__Group__2__Impl rule__DueDate__Group__3 ;
    public final void rule__DueDate__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1227:1: ( rule__DueDate__Group__2__Impl rule__DueDate__Group__3 )
            // InternalTodoDsl.g:1228:2: rule__DueDate__Group__2__Impl rule__DueDate__Group__3
            {
            pushFollow(FOLLOW_15);
            rule__DueDate__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DueDate__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DueDate__Group__2"


    // $ANTLR start "rule__DueDate__Group__2__Impl"
    // InternalTodoDsl.g:1235:1: rule__DueDate__Group__2__Impl : ( ( rule__DueDate__MonthAssignment_2 ) ) ;
    public final void rule__DueDate__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1239:1: ( ( ( rule__DueDate__MonthAssignment_2 ) ) )
            // InternalTodoDsl.g:1240:1: ( ( rule__DueDate__MonthAssignment_2 ) )
            {
            // InternalTodoDsl.g:1240:1: ( ( rule__DueDate__MonthAssignment_2 ) )
            // InternalTodoDsl.g:1241:2: ( rule__DueDate__MonthAssignment_2 )
            {
             before(grammarAccess.getDueDateAccess().getMonthAssignment_2()); 
            // InternalTodoDsl.g:1242:2: ( rule__DueDate__MonthAssignment_2 )
            // InternalTodoDsl.g:1242:3: rule__DueDate__MonthAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__DueDate__MonthAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getDueDateAccess().getMonthAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DueDate__Group__2__Impl"


    // $ANTLR start "rule__DueDate__Group__3"
    // InternalTodoDsl.g:1250:1: rule__DueDate__Group__3 : rule__DueDate__Group__3__Impl rule__DueDate__Group__4 ;
    public final void rule__DueDate__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1254:1: ( rule__DueDate__Group__3__Impl rule__DueDate__Group__4 )
            // InternalTodoDsl.g:1255:2: rule__DueDate__Group__3__Impl rule__DueDate__Group__4
            {
            pushFollow(FOLLOW_14);
            rule__DueDate__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DueDate__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DueDate__Group__3"


    // $ANTLR start "rule__DueDate__Group__3__Impl"
    // InternalTodoDsl.g:1262:1: rule__DueDate__Group__3__Impl : ( '-' ) ;
    public final void rule__DueDate__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1266:1: ( ( '-' ) )
            // InternalTodoDsl.g:1267:1: ( '-' )
            {
            // InternalTodoDsl.g:1267:1: ( '-' )
            // InternalTodoDsl.g:1268:2: '-'
            {
             before(grammarAccess.getDueDateAccess().getHyphenMinusKeyword_3()); 
            match(input,27,FOLLOW_2); 
             after(grammarAccess.getDueDateAccess().getHyphenMinusKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DueDate__Group__3__Impl"


    // $ANTLR start "rule__DueDate__Group__4"
    // InternalTodoDsl.g:1277:1: rule__DueDate__Group__4 : rule__DueDate__Group__4__Impl ;
    public final void rule__DueDate__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1281:1: ( rule__DueDate__Group__4__Impl )
            // InternalTodoDsl.g:1282:2: rule__DueDate__Group__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__DueDate__Group__4__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DueDate__Group__4"


    // $ANTLR start "rule__DueDate__Group__4__Impl"
    // InternalTodoDsl.g:1288:1: rule__DueDate__Group__4__Impl : ( ( rule__DueDate__DayAssignment_4 ) ) ;
    public final void rule__DueDate__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1292:1: ( ( ( rule__DueDate__DayAssignment_4 ) ) )
            // InternalTodoDsl.g:1293:1: ( ( rule__DueDate__DayAssignment_4 ) )
            {
            // InternalTodoDsl.g:1293:1: ( ( rule__DueDate__DayAssignment_4 ) )
            // InternalTodoDsl.g:1294:2: ( rule__DueDate__DayAssignment_4 )
            {
             before(grammarAccess.getDueDateAccess().getDayAssignment_4()); 
            // InternalTodoDsl.g:1295:2: ( rule__DueDate__DayAssignment_4 )
            // InternalTodoDsl.g:1295:3: rule__DueDate__DayAssignment_4
            {
            pushFollow(FOLLOW_2);
            rule__DueDate__DayAssignment_4();

            state._fsp--;


            }

             after(grammarAccess.getDueDateAccess().getDayAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DueDate__Group__4__Impl"


    // $ANTLR start "rule__QualifiedName__Group__0"
    // InternalTodoDsl.g:1304:1: rule__QualifiedName__Group__0 : rule__QualifiedName__Group__0__Impl rule__QualifiedName__Group__1 ;
    public final void rule__QualifiedName__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1308:1: ( rule__QualifiedName__Group__0__Impl rule__QualifiedName__Group__1 )
            // InternalTodoDsl.g:1309:2: rule__QualifiedName__Group__0__Impl rule__QualifiedName__Group__1
            {
            pushFollow(FOLLOW_16);
            rule__QualifiedName__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__QualifiedName__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__QualifiedName__Group__0"


    // $ANTLR start "rule__QualifiedName__Group__0__Impl"
    // InternalTodoDsl.g:1316:1: rule__QualifiedName__Group__0__Impl : ( RULE_ID ) ;
    public final void rule__QualifiedName__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1320:1: ( ( RULE_ID ) )
            // InternalTodoDsl.g:1321:1: ( RULE_ID )
            {
            // InternalTodoDsl.g:1321:1: ( RULE_ID )
            // InternalTodoDsl.g:1322:2: RULE_ID
            {
             before(grammarAccess.getQualifiedNameAccess().getIDTerminalRuleCall_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getQualifiedNameAccess().getIDTerminalRuleCall_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__QualifiedName__Group__0__Impl"


    // $ANTLR start "rule__QualifiedName__Group__1"
    // InternalTodoDsl.g:1331:1: rule__QualifiedName__Group__1 : rule__QualifiedName__Group__1__Impl ;
    public final void rule__QualifiedName__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1335:1: ( rule__QualifiedName__Group__1__Impl )
            // InternalTodoDsl.g:1336:2: rule__QualifiedName__Group__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__QualifiedName__Group__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__QualifiedName__Group__1"


    // $ANTLR start "rule__QualifiedName__Group__1__Impl"
    // InternalTodoDsl.g:1342:1: rule__QualifiedName__Group__1__Impl : ( ( rule__QualifiedName__Group_1__0 )* ) ;
    public final void rule__QualifiedName__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1346:1: ( ( ( rule__QualifiedName__Group_1__0 )* ) )
            // InternalTodoDsl.g:1347:1: ( ( rule__QualifiedName__Group_1__0 )* )
            {
            // InternalTodoDsl.g:1347:1: ( ( rule__QualifiedName__Group_1__0 )* )
            // InternalTodoDsl.g:1348:2: ( rule__QualifiedName__Group_1__0 )*
            {
             before(grammarAccess.getQualifiedNameAccess().getGroup_1()); 
            // InternalTodoDsl.g:1349:2: ( rule__QualifiedName__Group_1__0 )*
            loop10:
            do {
                int alt10=2;
                int LA10_0 = input.LA(1);

                if ( (LA10_0==28) ) {
                    alt10=1;
                }


                switch (alt10) {
            	case 1 :
            	    // InternalTodoDsl.g:1349:3: rule__QualifiedName__Group_1__0
            	    {
            	    pushFollow(FOLLOW_17);
            	    rule__QualifiedName__Group_1__0();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop10;
                }
            } while (true);

             after(grammarAccess.getQualifiedNameAccess().getGroup_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__QualifiedName__Group__1__Impl"


    // $ANTLR start "rule__QualifiedName__Group_1__0"
    // InternalTodoDsl.g:1358:1: rule__QualifiedName__Group_1__0 : rule__QualifiedName__Group_1__0__Impl rule__QualifiedName__Group_1__1 ;
    public final void rule__QualifiedName__Group_1__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1362:1: ( rule__QualifiedName__Group_1__0__Impl rule__QualifiedName__Group_1__1 )
            // InternalTodoDsl.g:1363:2: rule__QualifiedName__Group_1__0__Impl rule__QualifiedName__Group_1__1
            {
            pushFollow(FOLLOW_3);
            rule__QualifiedName__Group_1__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__QualifiedName__Group_1__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__QualifiedName__Group_1__0"


    // $ANTLR start "rule__QualifiedName__Group_1__0__Impl"
    // InternalTodoDsl.g:1370:1: rule__QualifiedName__Group_1__0__Impl : ( '.' ) ;
    public final void rule__QualifiedName__Group_1__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1374:1: ( ( '.' ) )
            // InternalTodoDsl.g:1375:1: ( '.' )
            {
            // InternalTodoDsl.g:1375:1: ( '.' )
            // InternalTodoDsl.g:1376:2: '.'
            {
             before(grammarAccess.getQualifiedNameAccess().getFullStopKeyword_1_0()); 
            match(input,28,FOLLOW_2); 
             after(grammarAccess.getQualifiedNameAccess().getFullStopKeyword_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__QualifiedName__Group_1__0__Impl"


    // $ANTLR start "rule__QualifiedName__Group_1__1"
    // InternalTodoDsl.g:1385:1: rule__QualifiedName__Group_1__1 : rule__QualifiedName__Group_1__1__Impl ;
    public final void rule__QualifiedName__Group_1__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1389:1: ( rule__QualifiedName__Group_1__1__Impl )
            // InternalTodoDsl.g:1390:2: rule__QualifiedName__Group_1__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__QualifiedName__Group_1__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__QualifiedName__Group_1__1"


    // $ANTLR start "rule__QualifiedName__Group_1__1__Impl"
    // InternalTodoDsl.g:1396:1: rule__QualifiedName__Group_1__1__Impl : ( RULE_ID ) ;
    public final void rule__QualifiedName__Group_1__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1400:1: ( ( RULE_ID ) )
            // InternalTodoDsl.g:1401:1: ( RULE_ID )
            {
            // InternalTodoDsl.g:1401:1: ( RULE_ID )
            // InternalTodoDsl.g:1402:2: RULE_ID
            {
             before(grammarAccess.getQualifiedNameAccess().getIDTerminalRuleCall_1_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getQualifiedNameAccess().getIDTerminalRuleCall_1_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__QualifiedName__Group_1__1__Impl"


    // $ANTLR start "rule__TodoDocument__NameAssignment_1"
    // InternalTodoDsl.g:1412:1: rule__TodoDocument__NameAssignment_1 : ( RULE_ID ) ;
    public final void rule__TodoDocument__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1416:1: ( ( RULE_ID ) )
            // InternalTodoDsl.g:1417:2: ( RULE_ID )
            {
            // InternalTodoDsl.g:1417:2: ( RULE_ID )
            // InternalTodoDsl.g:1418:3: RULE_ID
            {
             before(grammarAccess.getTodoDocumentAccess().getNameIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getTodoDocumentAccess().getNameIDTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TodoDocument__NameAssignment_1"


    // $ANTLR start "rule__TodoDocument__CategoriesAssignment_3"
    // InternalTodoDsl.g:1427:1: rule__TodoDocument__CategoriesAssignment_3 : ( ruleCategory ) ;
    public final void rule__TodoDocument__CategoriesAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1431:1: ( ( ruleCategory ) )
            // InternalTodoDsl.g:1432:2: ( ruleCategory )
            {
            // InternalTodoDsl.g:1432:2: ( ruleCategory )
            // InternalTodoDsl.g:1433:3: ruleCategory
            {
             before(grammarAccess.getTodoDocumentAccess().getCategoriesCategoryParserRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleCategory();

            state._fsp--;

             after(grammarAccess.getTodoDocumentAccess().getCategoriesCategoryParserRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TodoDocument__CategoriesAssignment_3"


    // $ANTLR start "rule__TodoDocument__TasksAssignment_4"
    // InternalTodoDsl.g:1442:1: rule__TodoDocument__TasksAssignment_4 : ( ruleTask ) ;
    public final void rule__TodoDocument__TasksAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1446:1: ( ( ruleTask ) )
            // InternalTodoDsl.g:1447:2: ( ruleTask )
            {
            // InternalTodoDsl.g:1447:2: ( ruleTask )
            // InternalTodoDsl.g:1448:3: ruleTask
            {
             before(grammarAccess.getTodoDocumentAccess().getTasksTaskParserRuleCall_4_0()); 
            pushFollow(FOLLOW_2);
            ruleTask();

            state._fsp--;

             after(grammarAccess.getTodoDocumentAccess().getTasksTaskParserRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TodoDocument__TasksAssignment_4"


    // $ANTLR start "rule__Category__NameAssignment_1"
    // InternalTodoDsl.g:1457:1: rule__Category__NameAssignment_1 : ( RULE_ID ) ;
    public final void rule__Category__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1461:1: ( ( RULE_ID ) )
            // InternalTodoDsl.g:1462:2: ( RULE_ID )
            {
            // InternalTodoDsl.g:1462:2: ( RULE_ID )
            // InternalTodoDsl.g:1463:3: RULE_ID
            {
             before(grammarAccess.getCategoryAccess().getNameIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getCategoryAccess().getNameIDTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Category__NameAssignment_1"


    // $ANTLR start "rule__Category__TasksAssignment_3"
    // InternalTodoDsl.g:1472:1: rule__Category__TasksAssignment_3 : ( ruleTask ) ;
    public final void rule__Category__TasksAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1476:1: ( ( ruleTask ) )
            // InternalTodoDsl.g:1477:2: ( ruleTask )
            {
            // InternalTodoDsl.g:1477:2: ( ruleTask )
            // InternalTodoDsl.g:1478:3: ruleTask
            {
             before(grammarAccess.getCategoryAccess().getTasksTaskParserRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleTask();

            state._fsp--;

             after(grammarAccess.getCategoryAccess().getTasksTaskParserRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Category__TasksAssignment_3"


    // $ANTLR start "rule__Task__DescriptionAssignment_1"
    // InternalTodoDsl.g:1487:1: rule__Task__DescriptionAssignment_1 : ( RULE_STRING ) ;
    public final void rule__Task__DescriptionAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1491:1: ( ( RULE_STRING ) )
            // InternalTodoDsl.g:1492:2: ( RULE_STRING )
            {
            // InternalTodoDsl.g:1492:2: ( RULE_STRING )
            // InternalTodoDsl.g:1493:3: RULE_STRING
            {
             before(grammarAccess.getTaskAccess().getDescriptionSTRINGTerminalRuleCall_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getTaskAccess().getDescriptionSTRINGTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__DescriptionAssignment_1"


    // $ANTLR start "rule__Task__CompletedAssignment_2_2"
    // InternalTodoDsl.g:1502:1: rule__Task__CompletedAssignment_2_2 : ( RULE_BOOLEAN ) ;
    public final void rule__Task__CompletedAssignment_2_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1506:1: ( ( RULE_BOOLEAN ) )
            // InternalTodoDsl.g:1507:2: ( RULE_BOOLEAN )
            {
            // InternalTodoDsl.g:1507:2: ( RULE_BOOLEAN )
            // InternalTodoDsl.g:1508:3: RULE_BOOLEAN
            {
             before(grammarAccess.getTaskAccess().getCompletedBOOLEANTerminalRuleCall_2_2_0()); 
            match(input,RULE_BOOLEAN,FOLLOW_2); 
             after(grammarAccess.getTaskAccess().getCompletedBOOLEANTerminalRuleCall_2_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__CompletedAssignment_2_2"


    // $ANTLR start "rule__Task__PriorityAssignment_3_2"
    // InternalTodoDsl.g:1517:1: rule__Task__PriorityAssignment_3_2 : ( rulePriority ) ;
    public final void rule__Task__PriorityAssignment_3_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1521:1: ( ( rulePriority ) )
            // InternalTodoDsl.g:1522:2: ( rulePriority )
            {
            // InternalTodoDsl.g:1522:2: ( rulePriority )
            // InternalTodoDsl.g:1523:3: rulePriority
            {
             before(grammarAccess.getTaskAccess().getPriorityPriorityEnumRuleCall_3_2_0()); 
            pushFollow(FOLLOW_2);
            rulePriority();

            state._fsp--;

             after(grammarAccess.getTaskAccess().getPriorityPriorityEnumRuleCall_3_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__PriorityAssignment_3_2"


    // $ANTLR start "rule__Task__TagAssignment_4_2"
    // InternalTodoDsl.g:1532:1: rule__Task__TagAssignment_4_2 : ( ruleTag ) ;
    public final void rule__Task__TagAssignment_4_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1536:1: ( ( ruleTag ) )
            // InternalTodoDsl.g:1537:2: ( ruleTag )
            {
            // InternalTodoDsl.g:1537:2: ( ruleTag )
            // InternalTodoDsl.g:1538:3: ruleTag
            {
             before(grammarAccess.getTaskAccess().getTagTagParserRuleCall_4_2_0()); 
            pushFollow(FOLLOW_2);
            ruleTag();

            state._fsp--;

             after(grammarAccess.getTaskAccess().getTagTagParserRuleCall_4_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__TagAssignment_4_2"


    // $ANTLR start "rule__Task__DueDateAssignment_5_2"
    // InternalTodoDsl.g:1547:1: rule__Task__DueDateAssignment_5_2 : ( ruleDueDate ) ;
    public final void rule__Task__DueDateAssignment_5_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1551:1: ( ( ruleDueDate ) )
            // InternalTodoDsl.g:1552:2: ( ruleDueDate )
            {
            // InternalTodoDsl.g:1552:2: ( ruleDueDate )
            // InternalTodoDsl.g:1553:3: ruleDueDate
            {
             before(grammarAccess.getTaskAccess().getDueDateDueDateParserRuleCall_5_2_0()); 
            pushFollow(FOLLOW_2);
            ruleDueDate();

            state._fsp--;

             after(grammarAccess.getTaskAccess().getDueDateDueDateParserRuleCall_5_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__DueDateAssignment_5_2"


    // $ANTLR start "rule__Task__CategoryAssignment_6_2"
    // InternalTodoDsl.g:1562:1: rule__Task__CategoryAssignment_6_2 : ( ( ruleQualifiedName ) ) ;
    public final void rule__Task__CategoryAssignment_6_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1566:1: ( ( ( ruleQualifiedName ) ) )
            // InternalTodoDsl.g:1567:2: ( ( ruleQualifiedName ) )
            {
            // InternalTodoDsl.g:1567:2: ( ( ruleQualifiedName ) )
            // InternalTodoDsl.g:1568:3: ( ruleQualifiedName )
            {
             before(grammarAccess.getTaskAccess().getCategoryCategoryCrossReference_6_2_0()); 
            // InternalTodoDsl.g:1569:3: ( ruleQualifiedName )
            // InternalTodoDsl.g:1570:4: ruleQualifiedName
            {
             before(grammarAccess.getTaskAccess().getCategoryCategoryQualifiedNameParserRuleCall_6_2_0_1()); 
            pushFollow(FOLLOW_2);
            ruleQualifiedName();

            state._fsp--;

             after(grammarAccess.getTaskAccess().getCategoryCategoryQualifiedNameParserRuleCall_6_2_0_1()); 

            }

             after(grammarAccess.getTaskAccess().getCategoryCategoryCrossReference_6_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Task__CategoryAssignment_6_2"


    // $ANTLR start "rule__Tag__NameAssignment"
    // InternalTodoDsl.g:1581:1: rule__Tag__NameAssignment : ( RULE_ID ) ;
    public final void rule__Tag__NameAssignment() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1585:1: ( ( RULE_ID ) )
            // InternalTodoDsl.g:1586:2: ( RULE_ID )
            {
            // InternalTodoDsl.g:1586:2: ( RULE_ID )
            // InternalTodoDsl.g:1587:3: RULE_ID
            {
             before(grammarAccess.getTagAccess().getNameIDTerminalRuleCall_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getTagAccess().getNameIDTerminalRuleCall_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Tag__NameAssignment"


    // $ANTLR start "rule__DueDate__YearAssignment_0"
    // InternalTodoDsl.g:1596:1: rule__DueDate__YearAssignment_0 : ( RULE_INT ) ;
    public final void rule__DueDate__YearAssignment_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1600:1: ( ( RULE_INT ) )
            // InternalTodoDsl.g:1601:2: ( RULE_INT )
            {
            // InternalTodoDsl.g:1601:2: ( RULE_INT )
            // InternalTodoDsl.g:1602:3: RULE_INT
            {
             before(grammarAccess.getDueDateAccess().getYearINTTerminalRuleCall_0_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getDueDateAccess().getYearINTTerminalRuleCall_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DueDate__YearAssignment_0"


    // $ANTLR start "rule__DueDate__MonthAssignment_2"
    // InternalTodoDsl.g:1611:1: rule__DueDate__MonthAssignment_2 : ( RULE_INT ) ;
    public final void rule__DueDate__MonthAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1615:1: ( ( RULE_INT ) )
            // InternalTodoDsl.g:1616:2: ( RULE_INT )
            {
            // InternalTodoDsl.g:1616:2: ( RULE_INT )
            // InternalTodoDsl.g:1617:3: RULE_INT
            {
             before(grammarAccess.getDueDateAccess().getMonthINTTerminalRuleCall_2_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getDueDateAccess().getMonthINTTerminalRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DueDate__MonthAssignment_2"


    // $ANTLR start "rule__DueDate__DayAssignment_4"
    // InternalTodoDsl.g:1626:1: rule__DueDate__DayAssignment_4 : ( RULE_INT ) ;
    public final void rule__DueDate__DayAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalTodoDsl.g:1630:1: ( ( RULE_INT ) )
            // InternalTodoDsl.g:1631:2: ( RULE_INT )
            {
            // InternalTodoDsl.g:1631:2: ( RULE_INT )
            // InternalTodoDsl.g:1632:3: RULE_INT
            {
             before(grammarAccess.getDueDateAccess().getDayINTTerminalRuleCall_4_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getDueDateAccess().getDayINTTerminalRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DueDate__DayAssignment_4"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000020000L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x00000000001C0000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000080002L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000100002L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000140000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000007680000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000000800000L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x000000000000F000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000000000080L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000008000000L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000010000000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000010000002L});

}