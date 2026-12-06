package com.blackberry.basl;

import android.net.Uri;
import android.provider.BaseColumns;
import android.provider.OpenableColumns;

/* JADX INFO: loaded from: classes.dex */
final class MessageContract {
    static final String AUTHORITY = "com.blackberry.message.provider";

    interface BaseMessageColumns {
    }

    protected interface BaseState {
        public static final long SENT = 16;
    }

    protected interface BaseSyncColumns {
    }

    protected interface EntityColumns {
    }

    interface MessageBodyColumns extends BaseColumns, BaseMessageColumns, SyncColumns {

        @Deprecated
        public static final String DATA = "data";
        public static final String MESSAGE_BODY_URI = "message_body_uri";
        public static final String MESSAGE_ID = "message_id";
        public static final String TYPE = "type";
    }

    protected interface MessageColumns extends BaseColumns, BaseMessageColumns {
        public static final String STATE = "state";
        public static final String TIMESTAMP = "timestamp";
    }

    protected interface SyncColumns extends BaseSyncColumns {
    }

    static final class Message implements OpenableColumns, EntityColumns, MessageColumns, SyncColumns {
        static final Uri CONTENT_URI = Uri.parse("content://com.blackberry.message.provider/message");
        static final String URI_SUFFIX = "message";

        static final class State implements BaseState {

            @Deprecated
            static final long FLAG_NOT_INCLUDE_QUOTED_TEXT = 8589934592L;
            static final long LOADED_STATE_COMPLETE = 281474976710656L;
            static final long LOADED_STATE_PARTIAL = 140737488355328L;

            State() {
            }
        }

        private Message() {
        }
    }

    static class MessageBody implements OpenableColumns, EntityColumns, MessageBodyColumns {
        static final Uri CONTENT_URI = Uri.parse("content://com.blackberry.message.provider/messagebody");
        static final String URI_SUFFIX = "messagebody";

        MessageBody() {
        }

        static final class Type {
            static final int HTML = 0;
            static final int TEXT = 1;

            Type() {
            }
        }
    }

    private MessageContract() {
    }
}
