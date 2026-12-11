/*
 * ============================================================================
 *  Copyright © 2002-2026 by Thomas Thrien.
 *  All Rights Reserved.
 * ============================================================================
 *  Licensed to the public under the agreements of the GNU Lesser General Public
 *  License, version 3.0 (the "License"). You may obtain a copy of the License at
 *
 *       http://www.gnu.org/licenses/lgpl.html
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 *  WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 *  License for the specific language governing permissions and limitations
 *  under the License.
 */

package org.tquadrat.foundation.lang.internal;

import static org.apiguardian.api.API.Status.INTERNAL;
import static org.apiguardian.api.API.Status.STABLE;

import java.io.IOException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamException;
import java.io.Serial;
import java.util.concurrent.Semaphore;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.lang.AutoSemaphore;

/**
 *  <p>{@summary The implementation of
 *  {@link AutoSemaphore}.} At the same time, this class extends
 *  {@link Semaphore}.</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: AutoSemaphoreImpl.java 1319 2026-12-04 15:07:41Z tquadrat $
 *  @since 0.25.2
 *
 *  @UMLGraph.link
 */
@ClassVersion( sourceVersion = "$Id: AutoSemaphoreImpl.java 1319 2026-12-04 15:07:41Z tquadrat $" )
@API( status = STABLE, since = "0.4.8" )
public final class AutoSemaphoreImpl extends Semaphore implements AutoSemaphore
{
        /*---------------*\
    ====** Inner Classes **====================================================
        \*---------------*/
    /**
     *  <p>{@summary The implementation of
     *  {@link AutoSemaphore.Token}.}</p>
     *
     *  @author Thomas Thrien - thomas.thrien@tquadrat.org
     *  @version $Id: AutoSemaphoreImpl.java 1319 2026-12-04 15:07:41Z tquadrat $
     *  @since 0.25.2
     *
     *  @UMLGraph.link
     */
    @ClassVersion( sourceVersion = "$Id: AutoSemaphoreImpl.java 1319 2026-12-04 15:07:41Z tquadrat $" )
    @API( status = INTERNAL, since = "0.25.2" )
    public final class TokenImpl implements AutoSemaphore.Token
    {
            /*------------*\
        ====** Attributes **===================================================
            \*------------*/
        /**
         *  <p>{@summary The number of permits to release on close.}</p>
         */
        private final int m_Permits;

            /*--------------*\
        ====** Constructors **=================================================
            \*--------------*/
        /**
         *  <p>{@summary {@constructor}}</p>
         *
         *  @param  permits The number of the acquired permits.
         */
        public TokenImpl( final int permits )
        {
            m_Permits = permits;
        }   //  TokenImpl()

            /*---------*\
        ====** Methods **======================================================
            \*---------*/
        /**
         *  {@inheritDoc}
         */
        @Override
        public final void close()
        {
            AutoSemaphoreImpl.this.release( m_Permits );
        }   //  close()

        /**
         *  {@inheritDoc}
         */
        @Override
        public final Semaphore getSemaphore() { return AutoSemaphoreImpl.this; }

        /**
         *  <p>{@summary Prevent deserialisation.}</p>
         *
         *  @param  ignored The input stream.
         *  @throws NotSerializableException    Always.
         */
        @SuppressWarnings( "unused" )
        private void readObject( final ObjectInputStream ignored ) throws IOException
        {
            throw new NotSerializableException( getClass().getName() );
        }   //  readObject()

        /**
         *  <p>{@summary Prevent deserialisation.}</p>
         *
         *  @throws NotSerializableException    Always.
         */
        @SuppressWarnings( "unused" )
        private void readObjectNoData() throws ObjectStreamException
        {
            throw new NotSerializableException( getClass().getName() );
        }   //  readObjectNoData()

        /**
         *  <p>{@summary Prevent serialisation.}</p>
         *
         *  @param  ignored The output stream.
         *  @throws NotSerializableException    Always.
         */
        @SuppressWarnings( "unused" )
        private void writeObject( final ObjectOutputStream ignored ) throws NotSerializableException
        {
            throw new NotSerializableException( getClass().getName() );
        }   //  writeObject()
    }
    //  class TokenImpl

        /*--------------*\
    ====** Constructors **=====================================================
        \*--------------*/
    /**
     *  <p>{@summary Creates an {@class} instance with the given number of
     *  permits and non-fair fairness setting.}</p>
     *
     *  @param  permits The initial number of permits available. This value may
     *      be negative, in which case releases must occur before any acquires
     *      will be granted.
     */
    public AutoSemaphoreImpl( final int permits )
    {
        super( permits );
    }   //  AutoSemaphoreImpl()

    /**
     *  <p>{@summary Creates an {@class} instance with the given number of
     *  permits and the given fairness setting.}</p>
     *
     *  @param  permits The initial number of permits available. This value may
     *      be negative, in which case releases must occur before any acquires
     *      will be granted.
     *  @param  fair    {@true} if this semaphore will guarantee first-in
     *      first-out granting of permits under contention, else {@false}.
     */
    public AutoSemaphoreImpl( final int permits, final boolean fair )
    {
        super( permits, fair );
    }   //  AutoSemaphoreImpl()

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  {@inheritDoc}
     */
    @Override
    @SuppressWarnings( "ReturnOfInnerClass" )
    public final Token acquireToken( final int permits ) throws InterruptedException, IllegalArgumentException
    {
        acquire( permits );
        final var retValue = new TokenImpl( permits );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  acquireToken()

    /**
     *  {@inheritDoc}
     */
    @Override
    @SuppressWarnings( "ReturnOfInnerClass" )
    public final Token acquireTokenUninterruptibly( final int permits ) throws IllegalArgumentException
    {
        acquireUninterruptibly( permits );
        final var retValue = new TokenImpl( permits );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  acquireTokenUninterruptibly()

    /**
     *  {@inheritDoc}
     */
    @Override
    public final Semaphore getSemaphore() { return this; }

    /**
     *  <p>{@summary Prevent deserialisation.}</p>
     *
     *  @param  ignored The input stream.
     *  @throws NotSerializableException    Always.
     */
    @Serial
    private void readObject( final ObjectInputStream ignored ) throws IOException
    {
        throw new NotSerializableException( getClass().getName() );
    }   //  readObject()

    /**
     *  <p>{@summary Prevent deserialisation.}</p>
     *
     *  @throws NotSerializableException    Always.
     */
    @Serial
    private void readObjectNoData() throws ObjectStreamException
    {
        throw new NotSerializableException( getClass().getName() );
    }   //  readObjectNoData()

    /**
     *  <p>{@summary Prevent serialisation.}</p>
     *
     *  @param  ignored The output stream.
     *  @throws NotSerializableException    Always.
     */
    @Serial
    private void writeObject( final ObjectOutputStream ignored ) throws NotSerializableException
    {
        throw new NotSerializableException( getClass().getName() );
    }   //  writeObject()
}
//  class AutoSemaphore

/*
 *  End of File
 */